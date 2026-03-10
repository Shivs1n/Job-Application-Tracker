package com.projects.JobTrackerApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projects.JobTrackerApplication.model.JobDetails;

public interface JobRepository extends JpaRepository<JobDetails,Integer> {

}
