package com.project.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.Model.ProjectEntity;

@Repository
public interface ProjectRepository extends JpaRepository<ProjectEntity, Long>{
     
	ProjectEntity findByAcno(long acno);

	Optional<ProjectEntity> findByAcno(double amount);
	
	 
}
