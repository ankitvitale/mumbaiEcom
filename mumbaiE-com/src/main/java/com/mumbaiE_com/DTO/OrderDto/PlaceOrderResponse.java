package com.mumbaiE_com.DTO.OrderDto;

import java.math.BigDecimal;
import java.util.List;

public class PlaceOrderResponse {
    private Long orderId;
    private BigDecimal totalAmount;
    private String paymentMethod;
    private String status;
    private List<OrderItemResponse> orderItems;

    // 🔑 Razorpay fields
    private String razorpayOrderId;
    private String keyId;

    public PlaceOrderResponse(Long orderId,
                              BigDecimal totalAmount,
                              String paymentMethod,
                              String status,
                              List<OrderItemResponse> orderItems,
                              String razorpayOrderId,
                              String keyId) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.orderItems = orderItems;
        this.razorpayOrderId = razorpayOrderId;
        this.keyId = keyId;
    }

    // getters & setters


    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public List<OrderItemResponse> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItemResponse> orderItems) { this.orderItems = orderItems; }

    public String getRazorpayOrderId() { return razorpayOrderId; }
    public void setRazorpayOrderId(String razorpayOrderId) { this.razorpayOrderId = razorpayOrderId; }

    public String getKeyId() { return keyId; }
    public void setKeyId(String keyId) { this.keyId = keyId; }

}
