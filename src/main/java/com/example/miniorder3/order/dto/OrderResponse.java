package com.example.miniorder3.order.dto;

import com.example.miniorder3.order.entity.Order;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;

@Getter
public class OrderResponse {

    private Long orderId;
    private Long productId;
    private String productName;
    private Integer productPrice;

    public OrderResponse(Order order){
        this.orderId = order.getId();
        this.productId = order.getProduct().getId();
        this.productName = order.getProduct().getName();
        this.productPrice = order.getProduct().getPrice();
    }

}
