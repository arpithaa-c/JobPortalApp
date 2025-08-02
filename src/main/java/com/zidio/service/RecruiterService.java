package com.zidio.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio.DTO.RecruiterDTO;
import com.zidio.entity.Recruiter;
import com.zidio.repository.RecruiterRepository;

@Service
public class RecruiterService {

	@Autowired
	private RecruiterRepository recruiterRepository;
	
	public RecruiterDTO creatRecruiterDTO(RecruiterDTO dto) {
		Recruiter recruiter = new Recruiter(dto.id, dto.name, dto.email, dto.phone, dto.companyName, dto.companyDescription, dto.companyWebsite);
		recruiter = recruiterRepository.save(recruiter);
		return new RecruiterDTO(
				recruiter.getId(),
				recruiter.getName(),
				recruiter.getEmail(),
				recruiter.getPhone(),
				recruiter.getCompanyName(),
				recruiter.getCompanyDescription(),
				recruiter.getCompanyWebsite());
	}
	
	public RecruiterDTO getRecruiterByEmail(String email) {
		Recruiter recruiter = recruiterRepository.findByEmail(email);
		if(recruiter == null)return null;
		return new RecruiterDTO(
				recruiter.getId(),
				recruiter.getName(),
				recruiter.getEmail(),
				recruiter.getPhone(),
				recruiter.getCompanyName(),
				recruiter.getCompanyDescription(),
				recruiter.getCompanyWebsite());
	}


	public RecruiterDTO getRecruiterById(Long id) {
		Optional<Recruiter> optionalRecruiter = recruiterRepository.findById(id);
		if(!optionalRecruiter.isPresent())return null;
		Recruiter recruiter = new Recruiter();
		return new RecruiterDTO(recruiter.getId(),
				recruiter.getName(),
				recruiter.getEmail(),
				recruiter.getPhone(),
				recruiter.getCompanyName(),
				recruiter.getCompanyDescription(),
				recruiter.getCompanyWebsite());
		
	}

}

