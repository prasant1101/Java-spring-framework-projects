package com.prasant.springSecurityDemo.controller;

import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class HelloController {

	@GetMapping("hello")
	public String greet(HttpServletRequest req) {
		return "Hello World" ;
	}
	
	@GetMapping("about")
	public String about(HttpServletRequest req) {
		return "PKB compnay"+ req.getSession().getId();
	}
	
}
