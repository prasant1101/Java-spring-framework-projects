package com.prasant.springDataJPA;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.servlet.ApplicationContextRequestMatcher;
import org.springframework.context.ApplicationContext;

import com.prasant.springDataJPA.model.Student;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringDataJpaApplication.class, args);
		
		StudentRepo repo = context.getBean(StudentRepo.class);
		
		Student s1 = context.getBean(Student.class);
		s1.setRollNo(103);
		s1.setName("Chanvi");
		s1.setMarks(99);
		
		Student s2 = context.getBean(Student.class);
		s2.setRollNo(102);
		s2.setName("Ruthvik");
		s2.setMarks(98);
		
		Student s3= context.getBean(Student.class);
		s3.setRollNo(101);
		s3.setName("Adhya");
		s3.setMarks(94);
		
		Student s4= context.getBean(Student.class);
		s4.setRollNo(101);
		s4.setName("Sagnika");
		s4.setMarks(90);
		
		//it will update 101 id, because Id = 101 is already present
		
//	    repo.save(s4);
		
//		repo.save(s1);
//		repo.save(s2);
//		repo.save(s3);
		
//		System.out.println(repo.findAll());
//		System.out.println(repo.findById(103));
		
//		Optional<Student> s = repo.findById(102);
//		System.out.println(s.orElse(new Student()));
		
//		System.out.println(repo.findByName("Chanvi"));
//		System.out.println(repo.findByMarks(99));
//		System.out.println(repo.findByMarksGreaterThan(97));
	    repo.delete(s3);
		
	}

}
