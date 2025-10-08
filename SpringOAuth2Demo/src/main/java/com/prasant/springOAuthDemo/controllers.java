package com.prasant.springOAuthDemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controllers {

	
	@GetMapping("hello")
	public String greet() {
		return "Hello To Authorization Example";
	}
}
