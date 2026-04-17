package com.vcube.orderService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.orderService.client.RestaurantClient;
import com.vcube.orderService.model.Order;
import com.vcube.orderService.repo.OrderRepo;
import com.vcube.orderService.response.FoodItems;
import com.vcube.orderService.response.OrderResponse;
import com.vcube.orderService.response.Restaurant;

@RestController

public class OrderController {
@Autowired
private OrderRepo orderRepo;
@Autowired
private RestaurantClient restaurantClient;

@PostMapping
public Order placeOrder(@RequestBody Order order) {
	return orderRepo.save(order);
}

@GetMapping("/{id}")
public ResponseEntity<OrderResponse> getOrderDetails(@PathVariable("id") int id){
	Order order=orderRepo.findById(id).orElseThrow();
	Restaurant restaurant =restaurantClient.getRestaurant(order.getRestaurantId());
	List<FoodItems> foodItems=restaurantClient.getFoods(order.getRestaurantId());
	FoodItems selected=foodItems.stream()
			                    .filter(f->f.getId().equals(order.getFoodItemId()))
			                    .findFirst()
                                .orElse(null);
	//return ResponseEntity.ok(new OrderResponse());
	return ResponseEntity.ok(new OrderResponse(order.getCustomerName(),restaurant,selected));
	
}
}
