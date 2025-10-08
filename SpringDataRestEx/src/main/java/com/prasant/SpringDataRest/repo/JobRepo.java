package com.prasant.SpringDataRest.repo;


import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.prasant.SpringDataRest.model.JobPost;


@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer>{
	
//	List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);

//	List<JobPost> findByPostProfileContainingIgnoreCaseOrPostDescContainingIgnoreCase(String keyword, String keyword2);

    
}
