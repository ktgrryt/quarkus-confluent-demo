package com.example;

public record OrderEvent(
        String orderId,
        String productName,
        int quantity) {
}
