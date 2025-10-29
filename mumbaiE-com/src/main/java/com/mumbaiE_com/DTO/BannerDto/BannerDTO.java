package com.mumbaiE_com.DTO.BannerDto;

public class BannerDTO {
    private Long id;
    private String name;
    private String image;
    private String category;
    private double discount; // in percentage

    public BannerDTO() {}

    public BannerDTO(Long id, String name, String image, String category, double discount) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.category = category;
        this.discount = discount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}