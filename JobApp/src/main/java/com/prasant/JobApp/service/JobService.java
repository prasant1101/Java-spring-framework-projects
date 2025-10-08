package com.prasant.JobApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prasant.JobApp.model.JobPost;
import com.prasant.JobApp.repo.JobRepo;


@Service
public class JobService {
	
	@Autowired
	private JobRepo repo;
	
	
	public void addJod(JobPost jobPost) {
		repo.addJob(jobPost);
		
	}
	
	public List<JobPost> getAllJobs(){
		return repo.getAllJobs();
	}

}
