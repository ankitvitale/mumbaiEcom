package com.mumbaiE_com.DTO.OrderDto;

public class OrderItemResponse {
    private Long id;
    private ProductWithVariantResponse product;
    private int quantity;
    private double price;
    private double discountedPrice;



    public OrderItemResponse(Long id, ProductWithVariantResponse product, int quantity, double price, double discountedPrice) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.discountedPrice = discountedPrice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProductWithVariantResponse getProduct() {
        return product;
    }

    public void setProduct(ProductWithVariantResponse product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(double discountedPrice) {
        this.discountedPrice = discountedPrice;
    }
}