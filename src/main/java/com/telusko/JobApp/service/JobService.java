package com.telusko.JobApp.service;
import com.telusko.JobApp.model.JobPost;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class JobService {

    @Autowired
    private JobService service;

    public void addJob(JobPost jobPost){
        service.addJob(jobPost);
        
    }
    public List<JobPost> getAllJobs(){
 return service.getAllJobs();
    }
}
