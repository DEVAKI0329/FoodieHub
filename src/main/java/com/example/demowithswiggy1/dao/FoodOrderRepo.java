package com.example.demowithswiggy1.dao;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demowithswiggy1.model.*;
public interface FoodOrderRepo extends JpaRepository<FoodOrder,Integer>{
	List<FoodOrder> findBydelivery(int pid);
}