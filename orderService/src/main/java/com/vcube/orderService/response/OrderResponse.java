package com.vcube.orderService.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
	String customerName; 
	Restaurant restaurant;
	FoodItems foodItems;
	
}
