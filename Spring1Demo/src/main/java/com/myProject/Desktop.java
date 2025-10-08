package com.myProject;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("com2")
@Scope("prototype")
public class Desktop implements Computer{
	
	public Desktop() {
		System.out.println("Desktop object created");
	}
	
	@Override
	public void compile() {
		System.out.println("Compiling using desktop....");
		// TODO Auto-generated method stub
		
	}

}
