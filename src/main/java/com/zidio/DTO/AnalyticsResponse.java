package com.zidio.DTO;

public class AnalyticsResponse {

	public Long totalStudents;
	public Long totalRecruiters;
	public Long totalJobPosts;
	public Long totalApplications;
    public Long totalAdmins;
	public String totalFileUploads;
	public String totalEmails;
	
public AnalyticsResponse() {}
	
	public AnalyticsResponse(Long totalStudents, Long totalRecruiters, Long totalJobPosts, Long totalApplications, Long totalAdmins, String totalFileUplaods, String totalEmails ) {
		this.totalStudents = totalStudents;
		this.totalRecruiters = totalRecruiters;
		this.totalJobPosts = totalJobPosts;
		this.totalApplications = totalApplications;
        this.totalAdmins = totalAdmins;
		this.totalFileUploads = totalFileUplaods;
		this.totalEmails = totalEmails;
	}

}
