package com.projects.JobTrackerApplication.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projects.JobTrackerApplication.Repository.JobRepository;
import com.projects.JobTrackerApplication.model.ApplicationStatus;
import com.projects.JobTrackerApplication.model.JobDetails;

@Service
public class JobTrackerAppServiceImpl implements JobTrackerAppService {
	
	@Autowired
	private JobRepository jobRepo;
	
	@Override
	public JobDetails addJob(JobDetails job) {
		 return (JobDetails) jobRepo.save(job);
	}
	
	@Override
	public List<JobDetails> getAllJobs(){
		return (List<JobDetails>) jobRepo.findAll();
	}
	
	@Override
	public JobDetails updateStatus(int id, ApplicationStatus status) {
		Optional<JobDetails> optionalJob = jobRepo.findById(id) ;
		JobDetails job ;
		if(optionalJob.isPresent()) {
			job= optionalJob.get();
			job.setApplicationStatus(status);
		}else {
			throw new RuntimeException("Job not found!!");
		}
		return jobRepo.save(job);
	}
	
	@Override
	public void deleteById(int id) {
		 jobRepo.deleteById(id);
		
	}
}
