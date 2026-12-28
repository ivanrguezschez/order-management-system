package com.irs.orderservice.service;

import com.irs.orderservice.client.ProductFeignClientService;
import com.irs.orderservice.dto.request.OrderItemRequest;
import com.irs.orderservice.dto.request.OrderRequest;
import com.irs.orderservice.dto.response.OrderItemResponse;
import com.irs.orderservice.dto.response.OrderResponse;
import com.irs.orderservice.dto.response.ProductResponse;
import com.irs.orderservice.entity.Order;
import com.irs.orderservice.entity.OrderItem;
import com.irs.orderservice.enums.OrderStatus;
import com.irs.orderservice.exception.OrderNotFoundException;
import com.irs.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    //private final ProductRestClientService productRestClientService;

    private final ProductFeignClientService productFeignClientService;

    @Transactional
    public OrderResponse createOrder(OrderRequest orderRequest) {
        Order order = new Order();
        order.setUserId(orderRequest.userId());
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderItemRequest orderItemRequest : orderRequest.items()) {
            //ProductResponse productResponse = this.productRestClientService.getProductById(orderItemRequest.productId());
            ProductResponse productResponse = this.productFeignClientService.getProductById(orderItemRequest.productId());

            OrderItem orderItem = new OrderItem();

            orderItem.setProductId(orderItemRequest.productId());
            orderItem.setQuantity(orderItemRequest.quantity());

            //BigDecimal unitPrice = orderItemRequest.unitPrice();
            BigDecimal unitPrice = productResponse.price();

            BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(orderItemRequest.quantity()));
            orderItem.setUnitPrice(unitPrice);
            orderItem.setLineTotal(lineTotal);
            order.addItem(orderItem);

            totalAmount = totalAmount.add(lineTotal);
        }
        order.setTotalAmount(totalAmount);

        Order orderSaved = this.orderRepository.save(order);

        return mapToResponse(orderSaved);
    }

    public List<OrderResponse> getAllOrders() {
        return this.orderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public OrderResponse getOrderById(Long id) {
        Order order = findById(id);
        return mapToResponse(order);
    }

    @Transactional
    public OrderResponse updateOrderStatus(Long id, OrderStatus status) {
        Order order = findById(id);
        order.setStatus(status);
        return mapToResponse(order);
    }

    private Order findById(Long id) {
        return this.orderRepository.findById(id)
                .orElseThrow(()-> new OrderNotFoundException("Orden con id " + id + " no encontrada"));
    }

    private OrderResponse mapToResponse(Order order){
        List<OrderItemResponse> itemResponses = order.getItems()
                .stream()
                .map(item -> new OrderItemResponse(
                        item.getProductId(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getLineTotal()
                )).toList();
        return new OrderResponse(
                order.getId(),
                order.getUserId(),
                itemResponses,
                order.getTotalAmount(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }
}
