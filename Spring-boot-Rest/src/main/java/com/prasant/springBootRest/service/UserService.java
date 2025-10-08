//package com.prasant.springBootRest.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import com.prasant.springBootRest.model.User;
//import com.prasant.springBootRest.repo.UserRepo;
//
//
//@Service
//public class UserService {
//
//	@Autowired
//	private UserRepo repo;
//	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
//	
//	public User addUser(User user) {
//	
//		user.setPassword(encoder.encode(user.getPassword()));
//		return repo.save(user);
//	}
//}
