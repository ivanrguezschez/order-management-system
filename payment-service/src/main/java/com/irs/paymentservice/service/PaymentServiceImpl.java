package com.irs.paymentservice.service;

import com.irs.paymentservice.dto.PaymentRequest;
import com.irs.paymentservice.dto.PaymentResponse;
import com.irs.paymentservice.entity.Payment;
import com.irs.paymentservice.enums.PaymentStatus;
import com.irs.paymentservice.exception.PaymentNotFoundException;
import com.irs.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    @Transactional
    public PaymentResponse createPayment(PaymentRequest paymentRequest) {
        Payment payment = new Payment();
        payment.setOrderId(paymentRequest.orderId());
        payment.setUserId(paymentRequest.userId());
        payment.setAmount(paymentRequest.amount());
        payment.setPaymentMethod(paymentRequest.paymentMethod());
        payment.setStatus(PaymentStatus.PENDING);
        Payment paymentSaved = this.paymentRepository.save(payment);

        return mapToResponse(paymentSaved);
    }

    public PaymentResponse getPaymentById(Long id) {
        Payment payment = this.paymentRepository.findById(id)
                .orElseThrow(()->
                        new PaymentNotFoundException("Pago con id " + id + " no encontrado"));
        return mapToResponse(payment);
    }

    public List<PaymentResponse> getPaymentsByOrderId(Long orderId) {
        return this.paymentRepository.findByOrderId(orderId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private PaymentResponse mapToResponse(Payment payment){
        return new PaymentResponse(
                payment.getId(),
                payment.getOrderId(),
                payment.getUserId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getStatus(),
                payment.getCreateAt()
        );
    }
}
