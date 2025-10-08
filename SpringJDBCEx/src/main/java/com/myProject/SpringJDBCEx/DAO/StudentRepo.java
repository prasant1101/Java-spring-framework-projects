package com.myProject.SpringJDBCEx.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.myProject.SpringJDBCEx.model.Student;

@Repository
public class StudentRepo {
	
	private JdbcTemplate jdbc;
	
	public JdbcTemplate getJdbc() {
		return jdbc;
	}

	@Autowired
	public void setJdbc(JdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}

	public void save(Student student) {
		
		String sql = "insert into Student(rollNo, name, marks) values (?, ?, ?)";
		
		int row = jdbc.update(sql, student.getRollNo(),
				student.getName(), student.getMarks());
		System.out.println(row+" affected");
	}

	public List<Student> findAll() {
		String query = "Select * from student";
		
//		RowMapper<Student> mapper = (rs,rowNum) -> {
//				Student std = new Student();
//				std.setRollNo(rs.getInt("rollNo"));
//				std.setName(rs.getString("name"));
//				std.setMarks(rs.getInt("marks"));
//				return std;
//		};
		return jdbc.query(query, (rs,rowNum) -> {
			Student std = new Student();
			std.setRollNo(rs.getInt("rollNo"));
			std.setName(rs.getString("name"));
			std.setMarks(rs.getInt("marks"));
			return std;
		});
	}

}
