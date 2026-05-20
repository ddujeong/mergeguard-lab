package com.mergeguard.lab.order.controller;

import org.springframework.web.bind.annotation.*;

import com.mergeguard.lab.common.response.ApiResponse;
import com.mergeguard.lab.order.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/{orderId}/pay")
    public ApiResponse<?> payOrder(@PathVariable Long orderId) {

        orderService.processPayment(orderId);

        return ApiResponse.success("PAYMENT_SUCCESS");
    }
}