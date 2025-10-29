package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.OrderDto.OrderItemRequest;
import com.mumbaiE_com.DTO.OrderDto.PlaceOrderRequest;
import com.mumbaiE_com.Entity.Order;
import com.mumbaiE_com.Entity.OrderItem;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-16T17:25:35+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public Order toOrder(PlaceOrderRequest request) {
        if ( request == null ) {
            return null;
        }

        Order order = new Order();

        order.setPaymentMethod( request.getPaymentMethod() );

        order.setStatus( "PENDING" );
        order.setCreatedAt( new java.util.Date() );

        return order;
    }

    @Override
    public OrderItem toOrderItem(OrderItemRequest request) {
        if ( request == null ) {
            return null;
        }

        OrderItem orderItem = new OrderItem();

        orderItem.setQuantity( request.getQuantity() );

        return orderItem;
    }

    @Override
    public List<OrderItem> toOrderItems(List<OrderItemRequest> requests) {
        if ( requests == null ) {
            return null;
        }

        List<OrderItem> list = new ArrayList<OrderItem>( requests.size() );
        for ( OrderItemRequest orderItemRequest : requests ) {
            list.add( toOrderItem( orderItemRequest ) );
        }

        return list;
    }
}
