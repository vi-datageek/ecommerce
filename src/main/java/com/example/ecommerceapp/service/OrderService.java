package com.example.ecommerceapp.service;

import com.example.ecommerceapp.dto.OrderItemRequestDTO;
import com.example.ecommerceapp.dto.OrderRequestDTO;
import com.example.ecommerceapp.entity.Customer;
import com.example.ecommerceapp.entity.Order;
import com.example.ecommerceapp.entity.OrderItem;
import com.example.ecommerceapp.entity.OrderStatus;
import com.example.ecommerceapp.entity.Product;
import com.example.ecommerceapp.exception.InsufficientStockException;
import com.example.ecommerceapp.exception.ResourceNotFoundException;
import com.example.ecommerceapp.repository.OrderRepository;
import com.example.ecommerceapp.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    private final ProductRepository productRepository;

    private final CustomerService customerService;

    public OrderService(
            OrderRepository orderRepository,
            ProductRepository productRepository,
            CustomerService customerService) {

        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.customerService = customerService;
    }

    @Transactional
    public Order placeOrder(OrderRequestDTO orderRequestDTO) {

        Customer customer = customerService.getCustomerById(orderRequestDTO.getCustomerId());

        Order order = new Order();

        order.setCustomer(customer);

        order.setStatus(OrderStatus.PLACED);

        List<OrderItem> orderItems = new ArrayList<>();

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderItemRequestDTO itemRequest : orderRequestDTO.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

            if (product.getStockAmount() < itemRequest.getQuantity()) {

                throw new InsufficientStockException(
                        "Insufficient stock for product: " + product.getProductName());
            }

            BigDecimal subtotal = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));

            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);

            orderItem.setProduct(product);

            orderItem.setQuantity(itemRequest.getQuantity());

            orderItem.setSubtotal(subtotal);

            orderItems.add(orderItem);

            totalAmount = totalAmount.add(subtotal);

            product.setStockAmount(product.getStockAmount() - itemRequest.getQuantity());

            if (product.getStockAmount() == 0) {

                product.setIsAvailable(false);
            }

        }
        order.setOrderItems(orderItems);

        order.setTotalOrderAmount(totalAmount);

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {

        return orderRepository.findAll();
   }

    public Order getOrderById(Long orderId) {

        return orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));
   }

    public List<Order> getOrdersByCustomerId(
            Long customerId) {

        return orderRepository
                .findByCustomerId(customerId);
   }

    @Transactional
    public Order cancelOrder(Long orderId) {

        Order order = getOrderById(orderId);

        if (OrderStatus.CANCELLED.equals(order.getStatus())) {

            throw new IllegalStateException(
                    "Order is already cancelled");
        }

        for (OrderItem orderItem : order.getOrderItems()) {

            Product product = orderItem.getProduct();

            product.setStockAmount(product.getStockAmount() + orderItem.getQuantity());

            if (product.getStockAmount() > 0) {

                product.setIsAvailable(true);
            }

        }
        order.setStatus(OrderStatus.CANCELLED);

        return orderRepository.save(order);
    }

}