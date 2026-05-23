package com.example.demowithswiggy1.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demowithswiggy1.dao.*;
import com.example.demowithswiggy1.model.*;


@RestController

@RequestMapping("/admin")
public class AdminController {

@Autowired
ResturantRepo r;
@Autowired
FoodItemRepo fr;
@Autowired
FoodOrderRepo order1;
@Autowired
UserRepo ur;

@PostMapping("/resturant")
public Resturant get1(@RequestBody Resturant re)
{
	return r.save(re);
}
@PostMapping("/food")
public FoodItem get2(@RequestBody FoodItem fi)
{
	return fr.save(fi);
}
@PutMapping("/assign/{oid}/{pid}")
public FoodOrder get3(@PathVariable int oid,@PathVariable int pid)
{
	FoodOrder fo=order1.findById(oid).get();
	User po=ur.findById(pid).get();
	fo.setDelivery(po);
	fo.setSt(OrderStatus.OUT_FOR_DELIVER);
	return order1.save(fo);
	
	
}
	
}
