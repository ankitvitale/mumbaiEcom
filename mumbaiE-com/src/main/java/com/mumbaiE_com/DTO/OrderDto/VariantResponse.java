package com.mumbaiE_com.DTO.OrderDto;

import java.util.List;

public class VariantResponse {
    private Long id;
    private String color;
    private Double price;
    private Integer qty;
    private String size;
    private List<String> imageUrls;

    public VariantResponse(Long id, String color, Double price, Integer qty, String size, List<String> imageUrls) {
        this.id = id;
        this.color = color;
        this.price = price;
        this.qty = qty;
        this.size = size;
        this.imageUrls = imageUrls;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        this.qty = qty;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public List<String> getImageUrls() {
        return imageUrls;
    }

    public void setImageUrls(List<String> imageUrls) {
        this.imageUrls = imageUrls;
    }
}