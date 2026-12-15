package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Company")
public class Company {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "companyId", updatable = false, nullable = false)
	private int companyId;
	private int userId;
	private String companyName;
	private String status;
	private String activities;
	private String typeOfCompany;
	private String contactNumber;
	private String ownerOrPartner;
	private String companyContact;
	private String establismentCardNo;
	private Date establismentCardExp;
	private Date licenseExp;
	private String licenseNumber;
	private Date expiryDate;
	private String eMailId;
	private String additionalRemarks;
	
	public Date getLicenseExp() {
		return licenseExp;
	}
	public void setLicenseExp(Date licenseExp) {
		this.licenseExp = licenseExp;
	}
	public String getAdditionalRemarks() {
		return additionalRemarks;
	}
	public void setAdditionalRemarks(String additionalRemarks) {
		this.additionalRemarks = additionalRemarks;
	}
	public String getLicenseNumber() {
		return licenseNumber;
	}
	public void setLicenseNumber(String licenseNumber) {
		this.licenseNumber = licenseNumber;
	}
	public String geteMailId() {
		return eMailId;
	}
	public void seteMailId(String eMailId) {
		this.eMailId = eMailId;
	}
	public String getOwnerOrPartner() {
		return ownerOrPartner;
	}
	public void setOwnerOrPartner(String ownerOrPartner) {
		this.ownerOrPartner = ownerOrPartner;
	}
	public String getCompanyContact() {
		return companyContact;
	}
	public void setCompanyContact(String companyContact) {
		this.companyContact = companyContact;
	}
	public String getEstablismentCardNo() {
		return establismentCardNo;
	}
	public void setEstablismentCardNo(String establismentCardNo) {
		this.establismentCardNo = establismentCardNo;
	}
	public Date getEstablismentCardExp() {
		return establismentCardExp;
	}
	public void setEstablismentCardExp(Date establismentCardExp) {
		this.establismentCardExp = establismentCardExp;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public int getCompanyId() {
		return companyId;
	}
	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getActivities() {
		return activities;
	}
	public void setActivities(String activities) {
		this.activities = activities;
	}
	public String getTypeOfCompany() {
		return typeOfCompany;
	}
	public void setTypeOfCompany(String typeOfCompany) {
		this.typeOfCompany = typeOfCompany;
	}

	

	
}
