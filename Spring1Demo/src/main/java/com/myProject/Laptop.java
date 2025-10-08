package com.myProject;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("com1")
@Primary
public class Laptop implements Computer {
	
	public Laptop() {
		System.out.println("Laptop object created");
	}

	@Override
	public void compile() {
		System.out.println("Compiling using laptop.....");
		// TODO Auto-generated method stub
		
	}

}
