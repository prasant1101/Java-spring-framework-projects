package com.prasant.EcomApp.Controller;

import java.net.http.HttpClient;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prasant.EcomApp.model.dto.OrderRequest;
import com.prasant.EcomApp.model.dto.OrderResponse;
import com.prasant.EcomApp.service.OrderService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OrderController {
	
	@Autowired
	OrderService orderService;
	
	@PostMapping("orders/place")
	public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request){
		
		OrderResponse response = orderService.placeOrder(request);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@GetMapping("orders")
	public ResponseEntity<List<OrderResponse>> getAllOrderResponses(){
		
		List<OrderResponse> responses = orderService.getAllOrderResponses();
		return new ResponseEntity<>(responses, HttpStatus.OK);
	}
	
	
	
}
