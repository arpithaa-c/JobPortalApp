package com.zidio.DTO;

import java.sql.Date;

import com.zidio.Enum.JobType;

public class JobPostDTO {

	public Long id;
	public String jobTitle;
	public String jobDescription;
	public JobType jobType;
	public String jobLocation;
	public String companyName;
	public String postedByEmail;
	public Date postedDate;
	
	
	public JobPostDTO() {}
	public JobPostDTO(Long id, String jobTitle, String jobDescription, JobType jobType, String jobLocation, String companyName, String postedByEmail, Date postedDate) {
		this.id=id;
		this.jobTitle = jobTitle;
		this.jobDescription = jobDescription;
		this.jobType = jobType;
		this.jobLocation = jobLocation;
		this.companyName = companyName;
		this.postedByEmail = postedByEmail;
		this.postedDate = postedDate;
	}

}
