package com.prasant.EcomApp.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.prasant.EcomApp.model.Order;
import com.prasant.EcomApp.model.OrderItem;
import com.prasant.EcomApp.model.Product;
import com.prasant.EcomApp.model.dto.OrderItemRequest;
import com.prasant.EcomApp.model.dto.OrderItemResponse;
import com.prasant.EcomApp.model.dto.OrderRequest;
import com.prasant.EcomApp.model.dto.OrderResponse;
import com.prasant.EcomApp.repo.OrderRepo;
import com.prasant.EcomApp.repo.ProductRepo;

@Service
public class OrderService {
	
	
	@Autowired
	OrderRepo orderRepo;
	
	@Autowired
	ProductRepo productRepo;

	public OrderResponse placeOrder(OrderRequest request) {
		
		String orderId = "ORD"+UUID.randomUUID().toString().substring(0, 8).toUpperCase();
		Order order = new Order();
		order.setOrderId(orderId);
		order.setCustomerName(request.customerName());
		order.setEmail(request.email());
		order.setStatus("Placed");
		order.setOrderDate(LocalDate.now());
		
		List<OrderItem> orderItems = new ArrayList<>();
		
		for(OrderItemRequest itemsRequest : request.items()) {
			
			Product product = productRepo.findById(itemsRequest.productId())
					.orElseThrow(()-> new RuntimeException("Product Not Found"));
			product.setStockQuantity(product.getStockQuantity()-itemsRequest.quantity());
			productRepo.save(product);
			
			OrderItem orderItem = new OrderItem().builder()
					.product(product)
					.quantity(itemsRequest.quantity())
					.totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemsRequest.quantity())))
					.order(order)
					.build();
			orderItems.add(orderItem);
		}
		
		order.setItems(orderItems);
		Order savedOrder = orderRepo.save(order);
		
		
		List<OrderItemResponse> itemResponses = new ArrayList<>();
		
		for(OrderItem item: order.getItems()) {
			OrderItemResponse orderItemResponse = new OrderItemResponse(
					item.getProduct().getName(),
					item.getQuantity(),
					item.getTotalPrice()
			);
			
			itemResponses.add(orderItemResponse);
			
		}
		
		OrderResponse response = new OrderResponse(
				savedOrder.getOrderId(),
				savedOrder.getCustomerName(),
				savedOrder.getEmail(),
				savedOrder.getStatus(),
				savedOrder.getOrderDate(),
				itemResponses
				);
		
		return response;
	}
	
	

	public List<OrderResponse> getAllOrderResponses() {
		List<Order> orders = orderRepo.findAll();
		List<OrderResponse> responses = new ArrayList<>();
		
		for(Order order : orders) {
			
			List<OrderItemResponse> itemReponses = new ArrayList<>();
			for(OrderItem orderItem : order.getItems()) {
				OrderItemResponse itemResponse = new OrderItemResponse(
						orderItem.getProduct().getName(),
						orderItem.getQuantity(),
						orderItem.getTotalPrice());
				
				itemReponses.add(itemResponse);
			}
			
			OrderResponse response = new OrderResponse(
					order.getOrderId(),
					order.getCustomerName(),
					order.getEmail(),
					order.getStatus(),
					order.getOrderDate(),
					itemReponses);
			
			responses.add(response);
		}
		
		
		return responses;
	}

}
