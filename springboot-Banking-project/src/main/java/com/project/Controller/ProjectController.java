package com.project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.project.Model.ProjectEntity;
import com.project.Service.ProjectService;

@Controller
@RequestMapping("/api")
public class ProjectController {
	
	
	@Autowired
	private ProjectService proserv;
	
	@GetMapping("/rajesh")
	public String rajesh() {
		return "rajesh";
	}
	
	@GetMapping("/home1")
	public String home1(@RequestParam("acno") long acno, ModelMap model) {
	    String name = ""; 

	    ProjectEntity updatedProject = proserv.getoneRecordById(acno);
	    model.addAttribute("project", updatedProject);
	    ProjectEntity project = new ProjectEntity(); 
        project.getAmount();
	    model.addAttribute("name", name);
	    return "home1"; 
	}


	
	@GetMapping("/home")
	public String Home(ModelMap model) {
		String name="";
		model.addAttribute("name",  name);
		
		return "home";
	}
	
	@GetMapping("/home/{sno}")
	public String getRecord(@PathVariable long sno,ModelMap model) {
		ProjectEntity pro=proserv.getoneRecordById(sno);
		 model.addAttribute("project", pro);
		return "home";
	}
	
	@GetMapping
	public List<ProjectEntity> alldata() {
		List<ProjectEntity> allrecords=proserv.getAllRecord();
		return allrecords;
	}
	
	@GetMapping("/createpage")
	public String createpage(ModelMap model) {
		model.addAttribute("project", new ProjectEntity());
		return "project/create";
	}
	
	@PostMapping("/create")
	public String createpages(@ModelAttribute("project") ProjectEntity project, ModelMap model) {
	    if (!project.getPwd().equals(project.getCnfpwd())) {
	        model.addAttribute("errorMessage", "Passwords do not match!");
	        return "create";  
	    }
	     
	    proserv.createProject(model, project); 
	    model.addAttribute("name", project.getName());  
	    return "home";  
	}

   @GetMapping("/depositpage")
   public String showDepositForm(ModelMap model) {
	   model.addAttribute("acno", 0L);
	   return "project/deposit";
   }
   
   
   @PostMapping("/deposit")
   public String deposit(@RequestParam("acno") long acno, @RequestParam("depositAmount") double depositAmount, ModelMap model) {
       try {
           ProjectEntity updatedProject = proserv.deposit(acno, depositAmount);
           model.addAttribute("project", updatedProject);
           model.addAttribute("name", updatedProject.getName());
//           model.addAttribute("message", updatedProject.getAmount());
           model.addAttribute("message", "Deposit successful! New balance: " + updatedProject.getAmount());
       } catch (RuntimeException e) {
           model.addAttribute("errorMessage", e.getMessage());
       }
//       return "redirect:/api/home1?acno=" + acno;
       return "home1";
   }


   @GetMapping("/withdrawpage")
   public String showWithdrawform(ModelMap model) {
	   model.addAttribute("acno", model);
	   return "project/withdraw";
   }

   @PostMapping("/withdraw")
   public String withdraw(@RequestParam("acno") long acno, 
                          @RequestParam("withdrawAmount") double withdrawAmount, 
                          ModelMap model) {
       try {
           ProjectEntity updatedProject = proserv.getoneRecordById2(acno, withdrawAmount);
           model.addAttribute("project", updatedProject);
           model.addAttribute("name", updatedProject.getName());
           model.addAttribute("message", "Withdrawal successful! New balance: " + updatedProject.getAmount());
       } catch (RuntimeException e) {
           model.addAttribute("errorMessage", e.getMessage());
       }
//       return "redirect:/api/home1?acno=" + acno; 
       return "home1";
   }

   @GetMapping("/checkbalancepage")
   public String showWithbalance(ModelMap model) {
       model.addAttribute("acno", "");
       return "project/checkbalance"; 
   }
   
   
   @PostMapping("/checkbalance")
   public String checkbalance(@RequestParam("acno") long acno, ModelMap model) {
       try {
           ProjectEntity project = proserv.getoneRecordById4(acno);
           if (project == null) {
               throw new RuntimeException("Account with acno " + acno + " not found");
           }

           
           model.addAttribute("name", project.getName());
           model.addAttribute("message", "Total balance: " + project.getAmount());

           return "home1"; 
       } catch (RuntimeException e) {
           model.addAttribute("errorMessage", e.getMessage());
           return "home1";  
       }
   }

   @GetMapping("/deletepage")
   public String deleteoneRecord(ModelMap model) {
	   model.addAttribute("acno", "");
       return "project/delete"; 
   }
   @PostMapping("/delete")
   public String delete(@RequestParam("acno") long acno, ModelMap model) {
       try {
           proserv.deleteRecord(acno); 
//           model.addAttribute("name", project.getName);
           model.addAttribute("message", "Account deleted successfully.");
       } catch (RuntimeException e) {
           model.addAttribute("errorMessage", e.getMessage());
       }
       
       return "home1"; 
   }
   
   
   @GetMapping("/about")
   public String aboutus() {
	   return "project/about";
   }
   
   @GetMapping("/transferpage")
   public String trasfer() {
	   return "project/transfer";
   }
   
   
   @PostMapping("/transfer")
   public String transfer(@RequestParam("senderno") long senderno,
                          @RequestParam("receiverno") long receiverno,
                          @RequestParam("amount") double amount,
                          ModelMap model) {
       try {
//           System.out.println("Sender Account No: " + senderno);
//           System.out.println("Receiver Account No: " + receiverno);
//           System.out.println("Transfer Amount: " + amount);

           ProjectEntity senderAccount = proserv.getoneRecordById1(senderno);
           if (senderAccount == null) {
               model.addAttribute("errorMessage", "Sender account not found.");
               return "home2";  
           }

           ProjectEntity receiverAccount = proserv.getoneRecordById1(receiverno);
           if (receiverAccount == null) {
               model.addAttribute("errorMessage", "Receiver account not found.");
               return "home2";  
           }

           // Call the service to perform the transfer
           String result = proserv.getOneRecordById5(senderno, receiverno, amount);
           
           // Add attributes to the model for successful transfer
           model.addAttribute("message", senderAccount.getName() + " transferred " + amount + " to " + receiverAccount.getName() + ". " + result);
//           model.addAttribute("senderName", senderAccount.getName());
//           model.addAttribute("receiverName", receiverAccount.getName());
//           model.addAttribute("amount", amount);
           
           return "home2";  // Ensure this matches the template name
       } catch (RuntimeException e) {
           model.addAttribute("errorMessage", e.getMessage());
           return "home2";  // Adjust this as necessary based on your error handling
       }
   }

}
