package com.project.Service;

import java.util.List;

import org.springframework.ui.ModelMap;

import com.project.Model.ProjectEntity;


public interface ProjectService {

	
	public List<ProjectEntity> getAllRecord();
	
	public ProjectEntity getoneRecordById(long id);
	
	public ProjectEntity createProject(ProjectEntity project);
	
	public ProjectEntity updateProject(long id, ProjectEntity updateproject);
	
	public void deleteRecord(long acno);

	ProjectEntity createProject(ModelMap model, ProjectEntity project);
	


	ProjectEntity deposit(long acno, double dispotAmount);
	
	ProjectEntity getoneRecordById1(double amount);
	
	ProjectEntity getoneRecordById2(long acno,  double withdrawAmount);

	ProjectEntity getoneRecordById3(long acno, double checkbalance);
	
	ProjectEntity getoneRecordById4(long acno);

	String getOneRecordById5(long senderno, long receiverno, double trasferamount);
}
