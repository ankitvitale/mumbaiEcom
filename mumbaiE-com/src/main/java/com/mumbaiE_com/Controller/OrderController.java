package com.mumbaiE_com.Controller;

import com.mumbaiE_com.Config.RazorpayConfig;
import com.mumbaiE_com.DTO.OrderDto.*;
import com.mumbaiE_com.Entity.Order;
import com.mumbaiE_com.Service.OrderService;
import com.razorpay.RazorpayClient;
import org.apache.commons.codec.binary.Hex;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    private final OrderService orderService;
    @Autowired
    private RazorpayConfig razorpayConfig;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/place")
    public ResponseEntity<PlaceOrderResponse> placeOrder(@RequestBody PlaceOrderRequest request) {
        try {
            // 1. Create local order
            Order order = orderService.placeOrder(request);

            // 2. Create Razorpay order
            RazorpayClient client = new RazorpayClient(razorpayConfig.getKeyId(), razorpayConfig.getKeySecret());

            JSONObject options = new JSONObject();
            options.put("amount", order.getTotalAmount().multiply(BigDecimal.valueOf(100))); // in paise
            options.put("currency", "INR");
            options.put("receipt", "order_rcptid_" + order.getId());

            com.razorpay.Order razorpayOrder = client.orders.create(options);

            // Save razorpayOrderId in DB
            order.setRazorpayOrderId(razorpayOrder.get("id"));

            orderService.save(order);

            // 3. Build response for frontend
            PlaceOrderResponse response = new PlaceOrderResponse(
                    order.getId(),
                    order.getTotalAmount(),
                    order.getPaymentMethod(),
                    order.getStatus(),
                    order.getOrderItems().stream()
                            .map(item -> new OrderItemResponse(
                                    item.getId(),
                                    new ProductWithVariantResponse(
                                            item.getProduct().getId(),
                                            item.getProduct().getName(),
                                            item.getProduct().getDescription(),
                                            item.getProduct().getCategory(), // adjust if category is String
                                            item.getProduct().getPickupLocation(),
                                            new VariantResponse(
                                                    item.getVariant().getId(),
                                                    item.getVariant().getColor(),
                                                    item.getVariant().getPrice(),
                                                    item.getVariant().getQty(),
                                                    item.getVariant().getSize(),
                                                    item.getVariant().getImageUrls()
                                            )
                                    ),
                                    item.getQuantity(),
                                    item.getPrice(),
                                    item.getDiscountedPrice()
                            ))
                            .toList(),
                    razorpayOrder.get("id"),
                    razorpayConfig.getKeyId()
            );




            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<String> verifyPayment(@RequestBody PaymentVerificationRequest request) {
        try {
            String payload = request.getRazorpayOrderId() + "|" + request.getRazorpayPaymentId();
            String generatedSignature = hmacSha256(payload, razorpayConfig.getKeySecret());

            if (generatedSignature.equals(request.getRazorpaySignature())) {
                // ✅ Mark order as paid
                orderService.markAsPaid(request.getRazorpayOrderId(), request.getRazorpayPaymentId());
                return ResponseEntity.ok("Payment verified successfully");
            } else {
                return ResponseEntity.badRequest().body("Invalid signature");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error verifying payment");
        }
    }

    private String hmacSha256(String data, String key) throws Exception {
        Mac sha256Hmac = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "HmacSHA256");
        sha256Hmac.init(secretKey);
        return Hex.encodeHexString(sha256Hmac.doFinal(data.getBytes()));
    }
}
