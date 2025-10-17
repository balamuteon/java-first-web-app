package com.example.firstwebapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.firstwebapp.model.Order;

@RestController
public class GreetingController {

	@GetMapping("/hello")
	public String sayHello() {
		return "Hello from your first Spring Boot web app!";
	}

	@GetMapping("/")
	public String welcomePage() {
		return "Welcome to the main page!";
	}

	@GetMapping("/greet/{name}")
	public String greetByName(@PathVariable String name) {
		return "Hello, " + name + "!";
	}

	@GetMapping("/welcome")
	public String welcomeUser(
			@RequestParam String firstName,
			@RequestParam(required = false, defaultValue = "") String lastName) {

		if (lastName.isBlank()) {
			return "Добро пожаловать, " + firstName + "!";
		}
		return "Добро пожаловать, " + firstName + " " + lastName + "!";
	}

	@GetMapping("/order/{id}")
	public Order getOrderInfo(
			@PathVariable int id,
			@RequestParam(required = false, defaultValue = "No comment") String comment) {
		return new Order(id, "Processing", comment);
	}
}
