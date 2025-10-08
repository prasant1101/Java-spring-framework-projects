package com.prasant.springBootRest.repo;


import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.prasant.springBootRest.model.JobPost;


@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer>{
	
	List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);

	List<JobPost> findByPostProfileContainingIgnoreCaseOrPostDescContainingIgnoreCase(String keyword, String keyword2);

//	@Query("SELECT j FROM JobPost j WHERE " +
//		       "LOWER(j.postProfile) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
//		       "LOWER(j.postDesc) LIKE LOWER(CONCAT('%', :keyword, '%'))")
//
//	List<JobPost> findByAllWords(@Param("keyword") String words);

//    private final JobPost jobPost;	
//	 List<JobPost> jobs = new ArrayList<>(Arrays.asList(
//
//	            new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2, List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),
//	            new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3, List.of("HTML", "CSS", "JavaScript", "React")),
//	            new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4, List.of("Python", "Machine Learning", "Data Analysis")),
//	            new JobPost(4, "Network Engineer", "Design and implement computer networks for efficient data communication", 5, List.of("Networking", "Cisco", "Routing", "Switching")),
//	            new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3, List.of("iOS Development", "Android Development", "Mobile App"))   
//	    ));
//
//
//    JobRepo(JobPost jobPost) {
//        this.jobPost = jobPost;
//    }
//
//	
//	public List<JobPost> getAllJobs(){
//		return jobs;
//	}
//	
//	public void addJob(JobPost jobPost) {
//		jobs.add(jobPost);
//		System.out.println(jobs);
//	}
//
//	public JobPost getJob(int postId) {
//		for(JobPost job: jobs) {
//			
//			if(job.getPostId()==postId) {
//				return job;
//			}
//			
//		}
//		return null;
//	}
//
//	public void updatePost(JobPost jobPost) {
//	
//		for(JobPost jp : jobs) {
//			if(jp.getPostId()==jobPost.getPostId()) {
//				jp.setPostProfile(jobPost.getPostProfile());
//				jp.setPostDesc(jobPost.getPostDesc());
//				jp.setReqExperience(jobPost.getReqExperience());
//				jp.setPostTechStack(jobPost.getPostTechStack());
//			}
//		}
//	}
//
//
//	public void deletePost(int postId) {
//		for(JobPost job : jobs) {
//			if(job.getPostId()==postId) {
//				jobs.remove(job);
//			}
//		}
//	}
    
}
