package com.projects.JobTrackerApplication.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;

import com.projects.JobTrackerApplication.Repository.JobRepository;
import com.projects.JobTrackerApplication.model.JobDetails;

public class JobScheduleService {
	@Autowired
	private JobRepository jobRepo;
	
	@Autowired
	private EmailService mail;
	
	
	@Scheduled(cron="0 0 9 * * ?")
	public void followUp() {
		List<JobDetails> job = jobRepo.findAll();
		LocalDate today = LocalDate.now();
		
		for(JobDetails i : job) {
			if(today.equals(i)) {
				mail.sendMail("shivukumarkakhandaki181@gmail.com", 
						"Follow up mail", 
						 "This is a follow up remainder for company "+i.getCompanyName()
						 );
			}
		}
	}
}
