package com.projects.JobTrackerApplication.Service;

import java.util.List;

import com.projects.JobTrackerApplication.model.ApplicationStatus;
import com.projects.JobTrackerApplication.model.JobDetails;

public interface JobTrackerAppService {
	//Adding a new job
	JobDetails addJob(JobDetails job);
	
	//Getting applied jobs
	List<JobDetails> getAllJobs() ;
	
	//Updating Status
	JobDetails updateStatus(int id, ApplicationStatus status);
	
	//Delete job
	void deleteById(int id);
	
}
