package com.example.firstwebapp.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.example.firstwebapp.model.Order;
import com.example.firstwebapp.service.OrderService;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

	@Mock
	private OrderService orderService;

	@InjectMocks
	private OrderController orderController;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();
	}

	@Test
	void getAllOrdersReturnsJsonArray() throws Exception {
		List<Order> orders = List.of(
				new Order(1, "Created", "first"),
				new Order(2, "Processing", "second"));
		when(orderService.getAllOrders()).thenReturn(orders);

		mockMvc.perform(get("/orders"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].id").value(1))
				.andExpect(jsonPath("$[0].status").value("Created"))
				.andExpect(jsonPath("$[1].comment").value("second"));
	}

	@Test
	void getOrderByIdReturnsJsonObject() throws Exception {
		Order order = new Order(10, "Created", "details");
		when(orderService.findOrderById(10)).thenReturn(Optional.of(order));

		mockMvc.perform(get("/orders/10"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(10))
				.andExpect(jsonPath("$.status").value("Created"))
				.andExpect(jsonPath("$.comment").value("details"));
	}

	@Test
	void createOrderPersistsAndReturnsEntity() throws Exception {
		Order saved = new Order(15, "Created", "new");
		when(orderService.createOrder(any(Order.class))).thenReturn(saved);

		mockMvc.perform(post("/orders")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"comment\":\"new\"}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(15))
				.andExpect(jsonPath("$.status").value("Created"))
				.andExpect(jsonPath("$.comment").value("new"));
	}
}
