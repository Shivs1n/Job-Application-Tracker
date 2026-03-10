package com.projects.JobTrackerApplication.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.projects.JobTrackerApplication.Service.EmailService;
import com.projects.JobTrackerApplication.Service.JobTrackerAppService;
import com.projects.JobTrackerApplication.model.ApplicationStatus;
import com.projects.JobTrackerApplication.model.JobDetails;

@RestController
public class JobTrackerAppController {
	
	@Autowired
	private JobTrackerAppService jobService;
	
	@Autowired
	private EmailService mail;
	
	@PostMapping("/addJob")
	public JobDetails addJob(@RequestBody JobDetails job) {
		return jobService.addJob(job);
	}
	
	@GetMapping("/getJobDetails")
		public List<JobDetails> getAllJobs() {
			return (List<JobDetails>) jobService.getAllJobs();
	}
	
	@PutMapping("/job/{id}/{status}")
	public JobDetails updateStatus(@PathVariable int id,
									@RequestParam ApplicationStatus status) {
		return jobService.updateStatus(id, status);
	}
	
	@DeleteMapping("jobId/{id}")
	public String deleteJobById(@PathVariable int id) {
		 jobService.deleteById(id);
		 return "Deleted Job with id number" + id;
	}
	
	
	
	
}
