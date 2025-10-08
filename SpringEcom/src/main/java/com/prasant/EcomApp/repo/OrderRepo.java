package com.prasant.EcomApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prasant.EcomApp.model.Order;



@Repository
public interface OrderRepo extends JpaRepository<Order, Integer>{
	
	<Optional>Order findByOrderId(String orderId);

}
