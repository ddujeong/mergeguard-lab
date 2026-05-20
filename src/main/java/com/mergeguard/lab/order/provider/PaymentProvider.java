package com.mergeguard.lab.order.provider;

import org.springframework.stereotype.Component;

@Component
public class PaymentProvider {

	public void requestPayment(Long orderId) {

	    validateProviderAccess(orderId);

	    System.out.println("secure payment request : " + orderId);
	}

	private void validateProviderAccess(Long orderId) {

	    if (orderId == null) {
	        throw new RuntimeException("PAYMENT_PROVIDER_ACCESS_DENIED");
	    }
	}
}