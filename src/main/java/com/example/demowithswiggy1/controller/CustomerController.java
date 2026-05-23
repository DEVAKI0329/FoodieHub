package com.example.demowithswiggy1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demowithswiggy1.model.*;
import com.example.demowithswiggy1.dao.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

	@Autowired
	FoodItemRepo fi;
	@Autowired
	FoodOrderRepo or;
	@Autowired
	UserRepo ur;
	
	@GetMapping("/foods")
	public List<FoodItem> get10()
	{
		return fi.findAll();
	}
	
	@PostMapping("/order/{cid}")
	public FoodOrder get11(@PathVariable int cid,@RequestBody List<Integer> foodids)
	{
		
		FoodOrder ob=new FoodOrder();
		ob.setCust(ur.findById(cid).get());
		ob.setItems(fi.findAllById(foodids));
		ob.setSt(OrderStatus.PLACED);
		return or.save(ob);
		
	}
	
	
}
