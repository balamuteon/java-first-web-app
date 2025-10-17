package com.example.firstwebapp.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.firstwebapp.model.Order;
import com.example.firstwebapp.repository.OrderRepository;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

	@Mock
	private OrderRepository orderRepository;

	@InjectMocks
	private OrderService orderService;

	@Test
	void getAllOrdersReturnsRepositoryData() {
		List<Order> orders = List.of(new Order(1, "Created", "comment"));
		when(orderRepository.findAll()).thenReturn(orders);

		List<Order> result = orderService.getAllOrders();

		assertThat(result).isEqualTo(orders);
	}

	@Test
	void findOrderByIdDelegatesToRepository() {
		Order order = new Order(7, "Created", "details");
		when(orderRepository.findById(7)).thenReturn(Optional.of(order));

		Optional<Order> result = orderService.findOrderById(7);

		assertThat(result).contains(order);
	}

	@Test
	void createOrderPersistsNewOrderWithDefaultStatus() {
		Order request = new Order();
		request.setComment("rush delivery");

		Order saved = new Order(99, "Created", "rush delivery");
		when(orderRepository.save(any(Order.class))).thenReturn(saved);

		Order result = orderService.createOrder(request);

		assertThat(result.getStatus()).isEqualTo("Created");
		assertThat(result.getComment()).isEqualTo("rush delivery");

		ArgumentCaptor<Order> entityCaptor = ArgumentCaptor.forClass(Order.class);
		verify(orderRepository).save(entityCaptor.capture());

		Order persisted = entityCaptor.getValue();
		assertThat(persisted.getId()).isNull();
		assertThat(persisted.getStatus()).isEqualTo("Created");
		assertThat(persisted.getComment()).isEqualTo("rush delivery");
	}
}
