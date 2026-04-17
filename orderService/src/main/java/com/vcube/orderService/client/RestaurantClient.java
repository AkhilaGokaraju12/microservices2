package com.vcube.orderService.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vcube.orderService.response.FoodItems;
import com.vcube.orderService.response.Restaurant;

@FeignClient(name="restaurantservice",url="http://localhost:3333/api/v1")
public interface RestaurantClient {
@GetMapping("/getRes/{id}")
Restaurant getRestaurant(@PathVariable("id") int id);

@GetMapping("/getitems/{id}")
List<FoodItems> getFoods(@PathVariable("id") int id);
	
}
