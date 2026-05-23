package com.example.demowithswiggy1.model;

import jakarta.persistence.*;

@Entity
public class FoodItem {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	String name;
	int price;
	@ManyToOne
	Resturant res;
	public FoodItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	public FoodItem(String name, int price, Resturant res) {
		super();
		this.name = name;
		this.price = price;
		this.res = res;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public Resturant getRes() {
		return res;
	}
	public void setRes(Resturant res) {
		this.res = res;
	}
	
	
	
	
}