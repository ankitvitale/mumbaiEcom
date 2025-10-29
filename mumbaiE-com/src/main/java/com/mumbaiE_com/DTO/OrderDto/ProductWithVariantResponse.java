package com.mumbaiE_com.DTO.OrderDto;

public class ProductWithVariantResponse {
    private Long id;
    private String name;
    private String description;
    private String category;
    private String pickupLocation;
    private VariantResponse variant;

    public ProductWithVariantResponse(Long id, String name, String description, String category,
                                      String pickupLocation, VariantResponse variant) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.pickupLocation = pickupLocation;
        this.variant = variant;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public VariantResponse getVariant() {
        return variant;
    }

    public void setVariant(VariantResponse variant) {
        this.variant = variant;
    }
}