package com.vcube.orderService.response;

import lombok.Data;

@Data
public class FoodItems {
	Integer id;
	String name;
	Double price;
	private Restaurant restaurant;
}
