package com.example.firstwebapp.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import com.example.firstwebapp.model.Order;
import com.example.firstwebapp.repository.OrderRepository;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> findOrderById(int id) {
        return orderRepository.findById(id);
    }

    public Order createOrder(Order request) {
        Order newOrder = new Order(null, "Created", request.getComment());
        return orderRepository.save(newOrder);
    }
}
