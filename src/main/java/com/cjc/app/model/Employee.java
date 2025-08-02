package com.cjc.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Table(name="EMPLOYEE_DTLS")
@Entity
public class Employee
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int eid;
	private String fullname;
	private String userName;
	private String emailId;
	private long mobileNo;
	private String Designation;
	private String password;
	private String birthDate;
	private long salary;
	private String gender;
	
	
	
	public Employee() 
	{
		super();
		// TODO Auto-generated constructor stub
	}



	public Employee(int eid, String fullname, String userName, String emailId, long mobileNo, String designation,
			String password, String birthDate, long salary, String gender)
	{
		super();
		this.eid = eid;
		this.fullname = fullname;
		this.userName = userName;
		this.emailId = emailId;
		this.mobileNo = mobileNo;
		Designation = designation;
		this.password = password;
		this.birthDate = birthDate;
		this.salary = salary;
		this.gender = gender;
	}



	public int getEid() {
		return eid;
	}



	public void setEid(int eid) {
		this.eid = eid;
	}



	public String getFullname() {
		return fullname;
	}



	public void setFullname(String fullname) {
		this.fullname = fullname;
	}



	public String getUserName() {
		return userName;
	}



	public void setUserName(String userName) {
		this.userName = userName;
	}



	public String getEmailId() {
		return emailId;
	}



	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}



	public long getMobileNo() {
		return mobileNo;
	}



	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}



	public String getDesignation() {
		return Designation;
	}



	public void setDesignation(String designation) {
		Designation = designation;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	public String getBirthDate() {
		return birthDate;
	}



	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}



	public long getSalary() {
		return salary;
	}



	public void setSalary(long salary) {
		this.salary = salary;
	}



	public String getGender() {
		return gender;
	}



	public void setGender(String gender) {
		this.gender = gender;
	}



	@Override
	public String toString() 
	{
		return "Employee [eid=" + eid + ", fullname=" + fullname + ", userName=" + userName + ", emailId=" + emailId
				+ ", mobileNo=" + mobileNo + ", Designation=" + Designation + ", password=" + password + ", birthDate="
				+ birthDate + ", salary=" + salary + ", gender=" + gender + "]";
	}
	
	
	
	
	
	
	
	
}
