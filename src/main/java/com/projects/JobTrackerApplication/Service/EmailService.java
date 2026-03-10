package com.projects.JobTrackerApplication.Service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.projects.JobTrackerApplication.model.JobDetails;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender mailSender;
	
	LocalDate today = LocalDate.now();
	public void sendMail(String to,String subject,String body) {
		SimpleMailMessage mail = new SimpleMailMessage();
		mail.setTo(to);
		mail.setSubject(subject);
		mail.setText(body);
		
		mailSender.send(mail);
	}
}
