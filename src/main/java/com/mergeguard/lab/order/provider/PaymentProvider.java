package com.mergeguard.lab.order.provider;

import org.springframework.stereotype.Component;

@Component
public class PaymentProvider {

    public void requestPayment(Long orderId) {

        System.out.println("payment request : " + orderId);
    }
}