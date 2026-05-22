package com.example.ecommerceapp.controller;

import com.example.ecommerceapp.dto.OrderRequestDTO;
import com.example.ecommerceapp.entity.Order;
import com.example.ecommerceapp.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(
            OrderService orderService) {

        this.orderService = orderService;
    }

    @PostMapping ("/place")
    public Order placeOrder(
            @RequestBody OrderRequestDTO orderRequestDTO) {

        return orderService.placeOrder(orderRequestDTO);
    }

    @GetMapping("/get/all")
    public List<Order> getAllOrders() {

        return orderService.getAllOrders();
    }

    @GetMapping("/get/{orderId}")
    public Order getOrderById(
            @PathVariable Long orderId) {

        return orderService.getOrderById(orderId);
    }

    @GetMapping("/customer/{customerId}")
    public List<Order> getOrdersByCustomerId(
            @PathVariable Long customerId) {

        return orderService
                .getOrdersByCustomerId(customerId);
    }

//    @PatchMapping("/cancel/{orderId}")
//    public Order cancelOrder(
//            @PathVariable Long orderId) {
//
//        return orderService.cancelOrder(orderId);
//
//    }

}