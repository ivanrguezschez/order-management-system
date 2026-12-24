package com.irs.paymentservice.service;

import com.irs.paymentservice.dto.PaymentRequest;
import com.irs.paymentservice.dto.PaymentResponse;

import java.util.List;

public interface PaymentService {

    PaymentResponse createPayment(PaymentRequest paymentRequest);

    PaymentResponse getPaymentById(Long id);

    List<PaymentResponse> getPaymentsByOrderId(Long orderId);
}
