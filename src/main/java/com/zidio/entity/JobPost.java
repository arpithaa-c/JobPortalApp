package com.zidio.entity;

import java.sql.Date;

import javax.persistence.*;

import com.zidio.Enum.JobType;

@Entity
@Table(name = "jobposts")

public class JobPost {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	
	private String jobTitle;
	private String jobDescription;
	private JobType jobType;
	private String jobLocation;
	private String companyName;
	private String postedByEmail;
	private Date postedDate;

	
	public JobPost() {}
	public JobPost(Long id, String jobTitle, String jobDescription, JobType jobType, String jobLocation, String companyName, String postedByEmail, Date postedDate) {
		this.id=id;
		this.jobTitle = jobTitle;
		this.jobDescription = jobDescription;
		this.jobType = jobType;
		this.jobLocation = jobLocation;
		this.companyName = companyName;
		this.postedByEmail = postedByEmail;
		this.postedDate = postedDate;
		
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getJobTitle() {
		return jobTitle;
	}
	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}
	public String getJobDescription() {
		return jobDescription;
	}
	public void setJobDescription(String jobDescription) {
		this.jobDescription = jobDescription;
	}
	public JobType getJobType() {
		return jobType;
	}
	public void setJobType(JobType jobType) {
		this.jobType = jobType;
	}
	public String getJobLocation() {
		return jobLocation;
	}
	public void setJobLocation(String jobLocation) {
		this.jobLocation = jobLocation;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getPostedByEmail() {
		return postedByEmail;
	}
	public void setPostedByEmail(String postedByEmail) {
		this.postedByEmail = postedByEmail;
	}
	public Date getPostedDate() {
		return postedDate;
	}
	public void setPostedDate(Date postedDate) {
		this.postedDate = postedDate;
	}
	
	
}
