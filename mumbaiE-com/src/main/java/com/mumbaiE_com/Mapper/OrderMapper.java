package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.OrderDto.OrderItemRequest;
import com.mumbaiE_com.DTO.OrderDto.PlaceOrderRequest;
import com.mumbaiE_com.Entity.Order;
import com.mumbaiE_com.Entity.OrderItem;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderItems", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "shippingAddress", ignore = true)
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "createdAt", expression = "java(new java.util.Date())")
    Order toOrder(PlaceOrderRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "order", ignore = true)
    @Mapping(target = "product", ignore = true)
    @Mapping(target = "variant", ignore = true)
    OrderItem toOrderItem(OrderItemRequest request);

    List<OrderItem> toOrderItems(List<OrderItemRequest> requests);
}
