package com.irs.orderservice.service;

import com.irs.orderservice.dto.request.OrderRequest;
import com.irs.orderservice.dto.response.OrderResponse;
import com.irs.orderservice.enums.OrderStatus;

import java.util.List;

public interface OrderService {

    OrderResponse createOrder(OrderRequest orderRequest);

    List<OrderResponse> getAllOrders();

    OrderResponse getOrderById(Long id);

    OrderResponse updateOrderStatus(Long id, OrderStatus status);
}
