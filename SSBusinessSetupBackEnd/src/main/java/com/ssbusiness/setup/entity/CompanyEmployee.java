package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CompanyEmployee")
public class CompanyEmployee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "companyEmployeeId", updatable = false, nullable = false)
	private int companyEmployeeId;
	private int categoryId;
	private String firstName;
	private String middleName;
	private String lastName;
	private String position;
	private String passportNumber;
	private Date expiry;
	private boolean passportWithUs;
	private boolean passportReturned;
	@Column(columnDefinition="TEXT")
	private String remarks;
	
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public int getCompanyEmployeeId() {
		return companyEmployeeId;
	}
	public void setCompanyEmployeeId(int companyEmployeeId) {
		this.companyEmployeeId = companyEmployeeId;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getMiddleName() {
		return middleName;
	}
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getPosition() {
		return position;
	}
	public void setPosition(String position) {
		this.position = position;
	}
	public String getPassportNumber() {
		return passportNumber;
	}
	public void setPassportNumber(String passportNumber) {
		this.passportNumber = passportNumber;
	}
	public Date getExpiry() {
		return expiry;
	}
	public void setExpiry(Date expiry) {
		this.expiry = expiry;
	}
	public boolean isPassportWithUs() {
		return passportWithUs;
	}
	public void setPassportWithUs(boolean passportWithUs) {
		this.passportWithUs = passportWithUs;
	}
	public boolean isPassportReturned() {
		return passportReturned;
	}
	public void setPassportReturned(boolean passportReturned) {
		this.passportReturned = passportReturned;
	}
	
}
