package com.mumbaiE_com.Service;


import com.mumbaiE_com.DTO.OrderDto.OrderItemRequest;
import com.mumbaiE_com.DTO.OrderDto.PlaceOrderRequest;

import com.mumbaiE_com.Entity.*;
import com.mumbaiE_com.Mapper.OrderHistoryMapper;
import com.mumbaiE_com.Mapper.OrderMapper;
import com.mumbaiE_com.Mapper.VariantMapper;
import com.mumbaiE_com.Repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ShippingAddressRepository shippingAddressRepository;
    private final ProductRepository productRepository;
    private final VariantRepository variantRepository;
    private final OrderMapper orderMapper;
    private final OrderHistoryMapper orderHistoryMapper;

    private final CartRepository cartRepository;
    private final VariantMapper variantMapper;

    private final CategorieRepository categorieRepository;

    private final BannerRepository bannerRepository;


    public OrderService(OrderRepository orderRepository,
                        UserRepository userRepository,
                        ShippingAddressRepository shippingAddressRepository,
                        ProductRepository productRepository,
                        VariantRepository variantRepository,
                        OrderMapper orderMapper,
                        OrderHistoryMapper orderHistoryMapper,
                        CartRepository cartRepository,
                        VariantMapper variantMapper,
                        CategorieRepository categorieRepository,
                        BannerRepository bannerRepository
    ) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.shippingAddressRepository = shippingAddressRepository;
        this.productRepository = productRepository;
        this.variantRepository = variantRepository;
        this.orderMapper = orderMapper;
        this.orderHistoryMapper =orderHistoryMapper;
        this.cartRepository =cartRepository;
        this.variantMapper=variantMapper;
        this.categorieRepository=categorieRepository;
        this.bannerRepository=bannerRepository;

    }
    @Transactional
    public Order placeOrder(PlaceOrderRequest request) {
        Order order = orderMapper.toOrder(request);

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        ShippingAddress shippingAddress = shippingAddressRepository.findById(request.getShippingAddressId())
                .orElseThrow(() -> new RuntimeException("Shipping address not found"));

        order.setUser(user);
        order.setShippingAddress(shippingAddress);

        double totalAmount = 0.0;
        List<OrderItem> orderItems = orderMapper.toOrderItems(request.getItems());

        for (int i = 0; i < orderItems.size(); i++) {
            OrderItem orderItem = orderItems.get(i);
            OrderItemRequest itemReq = request.getItems().get(i);

            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            Variant variant = variantRepository.findById(itemReq.getVariantId())
                    .orElseThrow(() -> new RuntimeException("Variant not found"));

            // Reduce stock
            if (variant.getQty() < itemReq.getQuantity()) {
                throw new RuntimeException("Not enough stock for variant: " + variant.getId());
            }
            variant.setQty(variant.getQty() - itemReq.getQuantity());
            variantRepository.save(variant);

            double price = variant.getPrice();

            // Apply discount from banner/category
            double discountPercentage = getDiscountForCategory(product.getCategory());
            double discountedPrice = calculateDiscountedPrice(price, discountPercentage);

            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setVariant(variant);
            orderItem.setPrice(price);
            orderItem.setDiscountedPrice(discountedPrice);
            orderItem.setQuantity(itemReq.getQuantity());

            totalAmount += discountedPrice * itemReq.getQuantity();
        }

        order.setOrderItems(orderItems);
        order.setTotalAmount(BigDecimal.valueOf(totalAmount));
        order.setStatus("PENDING");

        // Save order
        Order savedOrder = orderRepository.save(order);

        // Clear cart items
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
        cart.getCartItems().clear();
        cartRepository.save(cart);

        return savedOrder;
    }

    private double getDiscountForCategory(String category) {
        // Check if banner discount exists for category
        Optional<Banner> bannerOpt = bannerRepository.findByCategoryIgnoreCase(category);
        if (bannerOpt.isPresent()) return bannerOpt.get().getDiscount();

        // Optional: check categories table for fallback
        Optional<Categories> categoryOpt = categorieRepository.findByCategoryNameIgnoreCase(category);
        if (categoryOpt.isPresent()) {
            String categoryName = categoryOpt.get().getCategoryName();
            return bannerRepository.findByCategoryIgnoreCase(categoryName)
                    .map(Banner::getDiscount)
                    .orElse(0.0);
        }

        return 0.0; // no discount
    }

    private double calculateDiscountedPrice(double price, double discountPercentage) {
        return price - (price * discountPercentage / 100);
    }
    public Order save(Order order) {
        return orderRepository.save(order);
    }
    public void markAsPaid(String razorpayOrderId, String razorpayPaymentId) {
        // Find order by razorpayOrderId
        Order order = (Order) orderRepository.findByRazorpayOrderId(razorpayOrderId)
                .orElseThrow(() -> new RuntimeException("Order not found with RazorpayOrderId: " + razorpayOrderId));

        // Update payment details
        order.setRazorpayPaymentId(razorpayPaymentId);
        order.setStatus("PAID");  // or use Enum like OrderStatus.PAID
        order.setCreatedAt(new Date());
        // Save updated order
        orderRepository.save(order);
    }
}
