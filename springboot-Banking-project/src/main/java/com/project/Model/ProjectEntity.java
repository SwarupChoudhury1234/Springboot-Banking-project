package com.project.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="project")
public class ProjectEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long sno;
	
	private long acno;
	private String name;
	private String pwd;
	private String cnfpwd;
	private double amount;
	private String email;
	private String gender;
	private long phno;
	private String address;
	
	public long getSno() {
		return sno;
	}
	public void setSno(long sno) {
		this.sno=sno;
	}
	
	public long getAcno() {
		return acno;
	}
	public void setAcno(long acno) {
		this.acno=acno;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd=pwd;
	}
	
	public String getCnfpwd() {
		return cnfpwd;
	}
	public void setCnfpwd(String cnfpwd) {
		this.cnfpwd = cnfpwd;
	}
	
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	public long getPhno() {
		return phno;
	}
	public void setPhno(long phno) {
		this.phno = phno;
	}
	
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	public ProjectEntity() {
		
	}
	
	public ProjectEntity(long acno,String name,String pwd,String cnfpwd,double amount,String email,String gender,long phno,String address) {
		this.acno=acno;
		this.name=name;
		this.pwd=pwd;
		this.cnfpwd=cnfpwd;
		this.amount=amount;
		this.email=email;
		this.gender=gender;
		this.phno=phno;
		this.address=address;
	}
	
	public String toString() {
		return "project[ACCOUNT-NUMBER : "+acno+", NAME : "+name+",PASSWORD : "+pwd+", CONFORM_PASSWORD : "+cnfpwd+", AMOUNT : "+amount+", E-MAIL : "+email+", GENDER : "+gender+", PHONE-NUMBER : "+phno+", ADDRESS : "+address+"]";
	}


}
