package com.projects.JobTrackerApplication.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="job_details")
public class JobDetails {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="jobid")
	private int id;
	@Column(name="company_name")
	private String companyName;
	@Column(name="designation")
	private String designation;
	@Column(name="company_location")
	private String companyLocation;
	@Column(name="company_link")
	private String companyLink;
	@Column(name="application_status")
	@Enumerated(EnumType.STRING)
	private ApplicationStatus applicationStatus;
	@Column(name="notes")
	private String notes;
	@Column(name="applied_date")
	private LocalDate appliedDate;
	@Column(name="followup_date")
	private LocalDate followUpDate;
	@CreationTimestamp
	@Column(name="created_at",updatable=false)
	private LocalDateTime createdAt;
	@Override
	public String toString() {
		return "JobDetails [id=" + id + ", companyName=" + companyName + ", designation=" + designation
				+ ", companyLocation=" + companyLocation + ", companyLink=" + companyLink + ", applicationStatus="
				+ applicationStatus + ", notes=" + notes + ", appliedDate=" + appliedDate + ", followUpDate="
				+ followUpDate + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getCompanyLocation() {
		return companyLocation;
	}
	public void setCompanyLocation(String companyLocation) {
		this.companyLocation = companyLocation;
	}
	public String getCompanyLink() {
		return companyLink;
	}
	public void setCompanyLink(String companyLink) {
		this.companyLink = companyLink;
	}
	public ApplicationStatus getApplicationStatus() {
		return applicationStatus;
	}
	public void setApplicationStatus(ApplicationStatus applicationStatus) {
		this.applicationStatus = applicationStatus;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public LocalDate getAppliedDate() {
		return appliedDate;
	}
	public void setAppliedDate(LocalDate appliedDate) {
		this.appliedDate = appliedDate;
	}
	public LocalDate getFollowUpDate() {
		return followUpDate;
	}
	public void setFollowUpDate(LocalDate followUpDate) {
		this.followUpDate = followUpDate;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	@UpdateTimestamp
	@Column(name="updated_at")
	private LocalDateTime updatedAt;
}
