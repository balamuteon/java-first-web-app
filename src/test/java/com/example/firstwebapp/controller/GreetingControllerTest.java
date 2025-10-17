package com.example.firstwebapp.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(GreetingController.class)
class GreetingControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void helloEndpointReturnsGreeting() throws Exception {
		mockMvc.perform(get("/hello"))
				.andExpect(status().isOk())
				.andExpect(content().string("Hello from your first Spring Boot web app!"));
	}

	@Test
	void greetByNameReturnsPersonalizedMessage() throws Exception {
		mockMvc.perform(get("/greet/Alice"))
				.andExpect(status().isOk())
				.andExpect(content().string("Hello, Alice!"));
	}

	@Test
	void welcomeUserBuildsFullNameWhenProvided() throws Exception {
		mockMvc.perform(get("/welcome")
				.param("firstName", "Ivan")
				.param("lastName", "Petrov"))
				.andExpect(status().isOk())
				.andExpect(content().string("Добро пожаловать, Ivan Petrov!"));
	}

	@Test
	void welcomeUserOmitsLastNameWhenMissing() throws Exception {
		mockMvc.perform(get("/welcome")
				.param("firstName", "Anna"))
				.andExpect(status().isOk())
				.andExpect(content().string("Добро пожаловать, Anna!"));
	}
}
