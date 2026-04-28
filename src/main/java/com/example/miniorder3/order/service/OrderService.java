package com.example.miniorder3.order.service;

import com.example.miniorder3.order.dto.OrderRequest;
import com.example.miniorder3.order.dto.OrderResponse;
import com.example.miniorder3.order.entity.Order;
import com.example.miniorder3.product.entity.Product;
import com.example.miniorder3.product.repository.OrderRepository;
import com.example.miniorder3.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderResponse createOrder(OrderRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "해당 상품이 존재하지 않습니다. id=" + request.getProductId())
                );

        Order order = new Order(product);
        Order saved = orderRepository.save(order);
        return new OrderResponse(saved);

    }

    public OrderResponse getOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException(
                        "해당 주문이 존재하지 않습니다. id=" + id
                ));
        return new OrderResponse(order);
    }
}
