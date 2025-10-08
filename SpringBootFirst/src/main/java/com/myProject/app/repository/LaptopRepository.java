package com.myProject.app.repository;

import org.springframework.stereotype.Repository;

import com.myProject.app.model.Laptop;

@Repository
public class LaptopRepository {

	public void save(Laptop lap) {
		System.out.println("Saved in database.....");
	}

}
