package com.lsouzadev.dsup_aula01.services;

import com.lsouzadev.dsup_aula01.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double total(Order order) {
       return shippingService.shipment(order);
    }
}
