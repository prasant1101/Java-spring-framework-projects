package com.myProject.SpringJDBCEx.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myProject.SpringJDBCEx.DAO.StudentRepo;
import com.myProject.SpringJDBCEx.model.Student;

@Service
public class StudentService {
	
	private StudentRepo repo;
	
	

	public StudentRepo getRepo() {
		return repo;
	}


@Autowired
	public void setRepo(StudentRepo repo) {
		this.repo = repo;
	}



	public void addStudent(Student student) {
		repo.save(student);
	}


	public List<Student> getStudents() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	
}
