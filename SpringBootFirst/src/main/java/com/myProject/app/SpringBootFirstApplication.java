package com.myProject.app;

import java.security.Provider.Service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.myProject.app.model.Alien;
import com.myProject.app.model.Laptop;
import com.myProject.app.service.LaptopService;



@SpringBootApplication
public class SpringBootFirstApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootFirstApplication.class, args);
//	  System.out.println("Hello World");
		
//		Alien obj = context.getBean(Alien.class);
//		System.out.println(obj.getAge());
//		obj.code();
		
		LaptopService service = context.getBean(LaptopService.class);
		
		
		Laptop lap = context.getBean(Laptop.class);
		service.addLaptop(lap);
		
	}

}
