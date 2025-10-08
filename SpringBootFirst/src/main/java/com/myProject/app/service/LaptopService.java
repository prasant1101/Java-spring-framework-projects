package com.myProject.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.myProject.app.model.Laptop;
import com.myProject.app.repository.LaptopRepository;


@Service
public class LaptopService {
	
	@Autowired
	private LaptopRepository repository;

	public void addLaptop(Laptop lap) {
		System.out.println("method called....");
		repository.save(lap);
	}
	
	public boolean isGoodForProg(Laptop lap) {
		return true;
	}

}
