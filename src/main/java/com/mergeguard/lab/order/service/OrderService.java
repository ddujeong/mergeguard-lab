package com.mergeguard.lab.order.service;

import org.springframework.stereotype.Service;

import com.mergeguard.lab.order.provider.PaymentProvider;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final PaymentProvider paymentProvider;

    public void processPayment(Long orderId) {

    	validateOrder(orderId);
    	validatePaymentSecurity(orderId);
    	paymentProvider.requestPayment(orderId);
    }

    private void validateOrder(Long orderId) {

        if (orderId == null) {
            throw new RuntimeException("INVALID_ORDER");
        }
    }
    private void validatePaymentSecurity(Long orderId) {

        if (orderId <= 0) {
            throw new RuntimeException("INVALID_PAYMENT_REQUEST");
        }
    }
}