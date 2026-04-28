package com.example.miniorder3.order.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class OrderRequest {

    private Long productId;
}
