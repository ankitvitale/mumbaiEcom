package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.OrderDto.OrderHistoryResponse;
import com.mumbaiE_com.DTO.OrderDto.OrderItemResponse;
import com.mumbaiE_com.DTO.OrderDto.ProductWithVariantResponse;
import com.mumbaiE_com.DTO.OrderDto.VariantResponse;
import com.mumbaiE_com.Entity.Order;
import com.mumbaiE_com.Entity.OrderItem;
import com.mumbaiE_com.Entity.Product;
import com.mumbaiE_com.Entity.Variant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-16T17:25:36+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class OrderHistoryMapperImpl implements OrderHistoryMapper {

    @Override
    public OrderHistoryResponse toOrderHistoryResponse(Order order) {
        if ( order == null ) {
            return null;
        }

        Long orderId = null;
        List<OrderItemResponse> items = null;
        Date createdAt = null;
        Double totalAmount = null;
        String paymentMethod = null;
        String status = null;

        orderId = order.getId();
        items = orderItemListToOrderItemResponseList( order.getOrderItems() );
        createdAt = order.getCreatedAt();
        if ( order.getTotalAmount() != null ) {
            totalAmount = order.getTotalAmount().doubleValue();
        }
        paymentMethod = order.getPaymentMethod();
        status = order.getStatus();

        OrderHistoryResponse orderHistoryResponse = new OrderHistoryResponse( orderId, createdAt, totalAmount, paymentMethod, status, items );

        return orderHistoryResponse;
    }

    @Override
    public List<OrderHistoryResponse> toOrderHistoryResponses(List<Order> orders) {
        if ( orders == null ) {
            return null;
        }

        List<OrderHistoryResponse> list = new ArrayList<OrderHistoryResponse>( orders.size() );
        for ( Order order : orders ) {
            list.add( toOrderHistoryResponse( order ) );
        }

        return list;
    }

    @Override
    public OrderItemResponse toOrderItemResponse(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }

        ProductWithVariantResponse product = null;
        Long id = null;
        int quantity = 0;
        double price = 0.0d;
        double discountedPrice = 0.0d;

        product = toProductWithVariantResponse( orderItem.getProduct() );
        id = orderItem.getId();
        quantity = orderItem.getQuantity();
        price = orderItem.getPrice();
        discountedPrice = orderItem.getDiscountedPrice();

        OrderItemResponse orderItemResponse = new OrderItemResponse( id, product, quantity, price, discountedPrice );

        return orderItemResponse;
    }

    @Override
    public ProductWithVariantResponse toProductWithVariantResponse(Product product) {
        if ( product == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        String description = null;
        String category = null;
        String pickupLocation = null;

        id = product.getId();
        name = product.getName();
        description = product.getDescription();
        category = product.getCategory();
        pickupLocation = product.getPickupLocation();

        VariantResponse variant = null;

        ProductWithVariantResponse productWithVariantResponse = new ProductWithVariantResponse( id, name, description, category, pickupLocation, variant );

        return productWithVariantResponse;
    }

    @Override
    public VariantResponse toVariantResponse(Variant variant) {
        if ( variant == null ) {
            return null;
        }

        Long id = null;
        String color = null;
        Double price = null;
        Integer qty = null;
        String size = null;
        List<String> imageUrls = null;

        id = variant.getId();
        color = variant.getColor();
        price = variant.getPrice();
        qty = variant.getQty();
        size = variant.getSize();
        List<String> list = variant.getImageUrls();
        if ( list != null ) {
            imageUrls = new ArrayList<String>( list );
        }

        VariantResponse variantResponse = new VariantResponse( id, color, price, qty, size, imageUrls );

        return variantResponse;
    }

    protected List<OrderItemResponse> orderItemListToOrderItemResponseList(List<OrderItem> list) {
        if ( list == null ) {
            return null;
        }

        List<OrderItemResponse> list1 = new ArrayList<OrderItemResponse>( list.size() );
        for ( OrderItem orderItem : list ) {
            list1.add( toOrderItemResponse( orderItem ) );
        }

        return list1;
    }
}
