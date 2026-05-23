package com.example.demowithswiggy1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import com.example.demowithswiggy1.model.*;
import com.example.demowithswiggy1.dao.*;


@RestController
@RequestMapping("/delivery")
public class DeliverController {

	@Autowired
	FoodOrderRepo rr;
	
	@GetMapping("/orders/{pid}")
	public List<FoodOrder> get21(@PathVariable int pid)
	{
		return rr.findBydelivery(pid);
	}
	
	@PutMapping("/status/{oid}")
	public FoodOrder get22(@PathVariable int oid)
	{
		FoodOrder ob=rr.findById(oid).get();
        ob.setSt(OrderStatus.DELIVERD);
		return rr.save(ob);
	}
}