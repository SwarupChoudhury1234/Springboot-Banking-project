package com.project.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

import com.project.Model.ProjectEntity;
import com.project.Repository.ProjectRepository;


@Service
public class ProjectServiceImp implements ProjectService{
	
	@Autowired
	private ProjectRepository prorep;

	@Override
	public List<ProjectEntity> getAllRecord() {
	    return prorep.findAll(); 
	}


	@Override
	public ProjectEntity getoneRecordById(long id) {

    ProjectEntity pro=new ProjectEntity();
    pro.setSno(pro.getSno());
    pro.setAcno(pro.getAcno());
    pro.setName(pro.getName());
    pro.setAmount(pro.getAmount());
    pro.setAddress(pro.getAddress());
    pro.setPhno(pro.getPhno());
    return pro;
	}

	public ProjectEntity getoneRecordById1(long acno) {
		 return prorep.findById(acno).orElse(null); 
	}


	@Override
	public ProjectEntity updateProject(long id, ProjectEntity updateproject) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteRecord(long acno) {
	    ProjectEntity project = prorep.findByAcno(acno);
	    if (project == null) {
	        throw new RuntimeException("Account with acno " + acno + " not found.");
	    }
	    prorep.delete(project); 
	}




	@Override
	public ProjectEntity createProject(ModelMap model, ProjectEntity project) {
		
		return  prorep.save(project);
	}


	@Override
	public ProjectEntity createProject(ProjectEntity project) {
		
		return prorep.save(project);
//		return null;
	}

	@Override
	public ProjectEntity deposit(long acno, double depositAmount) {
	    // Fetch the project/account based on the account number
	    ProjectEntity project = prorep.findByAcno(acno);
	    
	    // Check if the project/account exists
	    if (project == null) {
	        throw new RuntimeException("Account with acno " + acno + " not found");
	    }

	    // Validate the deposit amount
	    if (depositAmount <= 0) {
	        throw new RuntimeException("Deposit amount must be greater than zero.");
	    }
	    
	    // Get the current balance
	    double currentBalance = project.getAmount();
	    
	    // Update the balance
	    project.setAmount(currentBalance + depositAmount);
	    
	    // Save the updated project/account
	    return prorep.save(project); 
	}

	@Override
	public ProjectEntity getoneRecordById2(long acno, double withdrawAmount) {
	    // Fetch the account details using the account number
	    ProjectEntity project = prorep.findByAcno(acno);
	    if (project == null) {
	        throw new RuntimeException("Account with acno " + acno + " not found");
	    }

	    // Get the current balance
	    double currentBalance = project.getAmount();

	    // Validate the withdrawal amount
	    if (withdrawAmount > currentBalance) {
	        throw new RuntimeException("Insufficient funds. Current balance: " + currentBalance);
	    }

	    // Update the balance
	    project.setAmount(currentBalance - withdrawAmount);

	    // Save the updated project and return it
	    return prorep.save(project);
	}


	@Override
	public ProjectEntity getoneRecordById3(long acno, double checkbalance) {
		ProjectEntity project = prorep.findByAcno(acno);
		
		double currentBalance =project.getAmount();
		
		project.setAmount(currentBalance);
	    return prorep.findByAcno(acno); 
	}


	@Override
	public ProjectEntity getoneRecordById4(long acno) {
	    return prorep.findByAcno(acno);  
	}


	@Override
	public String getOneRecordById5(long senderno, long receiverno, double trasferamount) {
		ProjectEntity senderAccount =prorep.findByAcno(senderno);
		ProjectEntity receiverAccount = prorep.findByAcno(receiverno);
		
		 if (senderAccount.getAmount() < trasferamount) {
		        throw new RuntimeException("Insufficient balance in sender's account.");
		    }
		 
		

		    // Perform the transfer
		 senderAccount.setAmount(senderAccount.getAmount() - trasferamount);
		    receiverAccount.setAmount(receiverAccount.getAmount() + trasferamount);

		    // Save the updated accounts
		    prorep.save(senderAccount);
		    prorep.save(receiverAccount);

		    return "Transfer successful.";
	}


	@Override
	public ProjectEntity getoneRecordById1(double amount) {
		 return prorep.findByAcno(amount).orElse(null); 
		
	}


}
