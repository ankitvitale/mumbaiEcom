package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.OrderDto.OrderHistoryResponse;

import com.mumbaiE_com.DTO.OrderDto.OrderItemResponse;
import com.mumbaiE_com.DTO.OrderDto.ProductWithVariantResponse;
import com.mumbaiE_com.DTO.OrderDto.VariantResponse;
import com.mumbaiE_com.Entity.Order;
import com.mumbaiE_com.Entity.OrderItem;
import com.mumbaiE_com.Entity.Product;
import com.mumbaiE_com.Entity.Variant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderHistoryMapper {
    // Map Order → OrderHistoryResponse
    @Mapping(source = "id", target = "orderId")
    @Mapping(source = "orderItems", target = "items")
    @Mapping(source = "createdAt", target = "createdAt")
    OrderHistoryResponse toOrderHistoryResponse(Order order);

    List<OrderHistoryResponse> toOrderHistoryResponses(List<Order> orders);

    // Map OrderItem → OrderItemResponse
    @Mapping(target = "product", source = "product")
    OrderItemResponse toOrderItemResponse(OrderItem orderItem);

    // Map Product → ProductWithVariantResponse WITHOUT variant
    @Mapping(target = "variant", ignore = true) // variant will be set manually
    ProductWithVariantResponse toProductWithVariantResponse(Product product);

    // Map Variant → VariantResponse
    VariantResponse toVariantResponse(Variant variant);
}