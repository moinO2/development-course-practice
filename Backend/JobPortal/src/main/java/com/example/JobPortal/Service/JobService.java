package com.example.JobPortal.Service;

import com.example.JobPortal.Model.JobPost;
import com.example.JobPortal.Repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    JobRepository jobRepository;

    public void addJob(JobPost jobPost){

        jobRepository.addJob(jobPost);
    }

    public List<JobPost> getAllJob(){

        return jobRepository.getAllJob();
    }
}
