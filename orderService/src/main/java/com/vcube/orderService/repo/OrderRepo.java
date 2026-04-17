package com.vcube.orderService.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.vcube.orderService.model.Order;

@Repository
public interface OrderRepo extends JpaRepository<Order,Integer> {

}
