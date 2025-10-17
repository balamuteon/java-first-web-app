package com.example.firstwebapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.firstwebapp.model.Order;
import com.example.firstwebapp.service.OrderService;

@RestController
public class OrderController {

	private final OrderService orderService;

	@Autowired
	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@GetMapping("/orders")
	public List<Order> getAllOrders() {
		return orderService.getAllOrders();
	}

	@GetMapping("/orders/{id}")
	public Optional<Order> getOrderById(@PathVariable int id) {
		return orderService.findOrderById(id);
	}

	@PostMapping("/orders")
	public Order createOrder(@RequestBody Order newOrder) {
		return orderService.createOrder(newOrder);
	}
}
