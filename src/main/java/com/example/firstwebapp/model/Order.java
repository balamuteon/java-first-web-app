package com.example.firstwebapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String status;
	private String comment;

	public Order() {
	}

	public Order(Integer id, String status, String comment) {
		this.id = id;
		this.status = status;
		this.comment = comment;
	}

	public Integer getId() {
		return id;
	}

	public String getStatus() {
		return status;
	}

	public String getComment() {
		return comment;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}
}
