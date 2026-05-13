package com.rikkei.ecommerce;

import com.rikkei.ecommerce.service.OrderCancelService;

public class Main {
    public static void main(String[] args) {
        new OrderCancelService().cancelOrder(1L);
    }
}
