package com.myProject.app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@	Component
@Primary
public class Desktop implements Computer{
	
	
	CPU cpu;
	
	public CPU getCpu() {
		return cpu;
	}
	@Autowired
	public void setCpu(CPU cpu) {
		this.cpu = cpu;
	}

	public void compile() {
		
		System.out.println("Compiling using Desktop.....");
		cpu.execute();
	}

}
