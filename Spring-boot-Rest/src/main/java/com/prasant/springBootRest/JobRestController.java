package com.prasant.springBootRest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.prasant.springBootRest.model.JobPost;
import com.prasant.springBootRest.service.JobService;




@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {
	
	@Autowired
	private JobService service;
//	@Autowired
//	private UserService userService;
	
	
	@GetMapping(path = "jobPosts" ) //, produces = {"application/json"} inside Mapping, it means we want our data in json, if we try to get data in xml format it will not show the data
//	@ResponseBody (if we want responsebody only then we can use RestController)
	public List<JobPost> getAllJobs() {
		return service.getAllJobs();
	}
	
	
	@GetMapping(path = "jobPost/{postId}")
	
	public JobPost getJob(@PathVariable("postId") int postId) {
		return service.getJob(postId);
		
	}
	
	@GetMapping("jobPosts/keyword/{keyword}")
	public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword) {
		 System.out.println("Received keyword: [" + keyword + "]");
		return service.search(keyword);
		
	}
	
	@PostMapping(path="jobPost")//, consumes = {"application/xml"}
	public JobPost addJob(@RequestBody JobPost jobPost) {
		service.addJod(jobPost);
		return getJob(jobPost.getPostId());
	}
	
	@PutMapping("jobPost")
	public JobPost updatePost(@RequestBody JobPost jobPost) {
		service.updatePost(jobPost);
		return service.getJob(jobPost.getPostId());
	}
	
	@DeleteMapping("jobPost/{postId}")
	public String deletePost(@PathVariable int postId) {
		service.deletePost(postId);
		return "Deleted";
	}
	
	
	@GetMapping("load")
	public String loadData()
	{
		service.load();
		return "Success";
	}
	
//	@PostMapping("register")
//	public User register(@RequestBody User user) {
//		return userService.addUser(user);
//	}

}
