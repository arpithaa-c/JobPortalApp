package com.zidio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.zidio.entity.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long>{
	List<Application>findByStudentId(Long studentId);
	List<Application>findByJobId(Long jobId);
	Optional<Application> findById(Long id);
}
