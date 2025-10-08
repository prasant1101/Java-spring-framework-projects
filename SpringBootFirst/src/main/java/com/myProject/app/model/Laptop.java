package com.myProject.app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {
	
	@Autowired
	CPU cpu;
	
	public CPU getCpu() {
		return cpu;
	}
	@Autowired
	public void setCpu(CPU cpu) {
		this.cpu = cpu;
	}

	
	public void compile() {
		
		System.out.println("Compiling using Laptop......");
		cpu.execute();
	}

}
