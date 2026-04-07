package com.lsouzadev.dsup_aula01;

import com.lsouzadev.dsup_aula01.entities.Order;
import com.lsouzadev.dsup_aula01.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class DsupAula01Application implements CommandLineRunner {

    private final Order order;
    private final OrderService orderService;

    public DsupAula01Application(Order order, OrderService orderService) {
        this.order = order;
        this.orderService = orderService;
    }

    public static void main(String[] args) {
        SpringApplication.run(DsupAula01Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Scanner sc = new Scanner(System.in);
        double total = 0.0;

        for (int i = 0; i <= 2; i++) {
            System.out.print("");
            order.setCode(sc.nextInt());

            System.out.print("");
            order.setBasic(sc.nextDouble());

            System.out.print("");
            order.setDiscount(sc.nextDouble());

            total = orderService.total(order);

            System.out.println("Pedido código: " + order.getCode());
            System.out.println("Valor total: " + total);
        }
        sc.close();
    }
}
