package com.example.demowithswiggy1.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class FoodOrder {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	@ManyToOne
	User cust;
	@ManyToOne
	User delivery;
	
	@ManyToMany
	List<FoodItem> items;

	@Enumerated(EnumType.STRING)
	OrderStatus st;
	
	public FoodOrder() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FoodOrder(User cust, User delivery, List<FoodItem> items, OrderStatus st) {
		super();
		this.cust = cust;
		this.delivery = delivery;
		this.items = items;
		this.st = st;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public User getCust() {
		return cust;
	}

	public void setCust(User cust) {
		this.cust = cust;
	}

	public User getDelivery() {
		return delivery;
	}

	public void setDelivery(User delivery) {
		this.delivery = delivery;
	}

	public List<FoodItem> getItems() {
		return items;
	}

	public void setItems(List<FoodItem> items) {
		this.items = items;
	}

	public OrderStatus getSt() {
		return st;
	}

	public void setSt(OrderStatus st) {
		this.st = st;
	}

	

}