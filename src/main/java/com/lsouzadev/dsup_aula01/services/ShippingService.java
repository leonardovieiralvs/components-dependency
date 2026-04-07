package com.lsouzadev.dsup_aula01.services;

import com.lsouzadev.dsup_aula01.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    // frete

    public double shipment(Order order) {
        double discount = 0;

        if (order.getBasic() < 100) {
            discount = order.getBasic() * order.getDiscount() / 100;
            return order.getBasic() - discount + 20.0;
        }

        if (order.getBasic() > 100 && order.getBasic() < 200) {
            discount = order.getBasic() * order.getDiscount() / 100;
            return order.getBasic() - discount + 12.0;
        }

        discount = order.getBasic() * order.getDiscount() / 100;
        return order.getBasic() - discount;
    }
}
