package com.myProject.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import com.myProject.Alien;
import com.myProject.Computer;
import com.myProject.Desktop;
import com.myProject.Laptop;

@Configuration
@ComponentScan("com.myProject")
public class AppConfig {
	
//	@Bean
//	public Alien alien(@Qualifier("desktop1") Computer com) {
//		
//		Alien obj= new Alien();
//		obj.setAge(25);
//		obj.setCom(com);
//		return obj;
//	}
//
////	@Bean(name = {"com2", "desk", "beast"})
//	@Bean
////	@Scope("prototype")
//	public Desktop desktop1() {
//		return new Desktop();
//	}
//	
//	@Bean
////	@Primary
//	public Laptop laptop() {
//		return new Laptop();
//	}
}
