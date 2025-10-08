package com.myProject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Alien {
	
	
	@Value("30")
	private int age ;
	
//	@Autowired // Field Injection - not prefer to use
//	@Qualifier("com1")
	private Computer com;
	
	
	public Alien() {
		System.out.println("Object created...");
	}
	
//	public Alien(int age, Computer com) {
//		System.out.println("Parameterized Object created...");
//		this.age = age;
//		this.com=com;
//	}
	
	
	
	public int getAge() {
		return age;
	}
	


	

	public Computer getCom() {
		return com;
	}


	@Autowired // Setter Injection -prefer to use
//	@Qualifier("com2") // Qualifier gets higher priority than Primary
	public void setCom(Computer com) {
		this.com = com;
	}



	public void setAge(int age) {
		System.out.println("Setter called...");
		this.age = age;
	}



	public void code() {
		System.out.println("Coding....");
		com.compile();
	}

}
