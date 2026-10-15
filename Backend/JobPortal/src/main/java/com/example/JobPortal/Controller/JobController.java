package com.example.JobPortal.Controller;

import com.example.JobPortal.Service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import com.example.JobPortal.Model.JobPost;

@RestController
public class JobController {

	@Autowired
	JobService jobService;
	
	@RequestMapping("/")
	public String home() {
		JobPost jobPost= new JobPost();
		System.out.println(jobPost.toString());
		
		return "home";
	}

	@PostMapping("/addjob")
	public String addJob(@RequestBody JobPost jobPost){
		jobService.addJob(jobPost);

		return "Success";
	}

	@GetMapping("/getalljob")
    public List<JobPost> getAllPost(){

		return jobService.getAllJob();

	}

}
