package com.ssbusiness.setup.dto;

import java.sql.Date;

public class SSCompanyListDto {

	private int companyListId;
	private int categoryId;
	private String companyNameAndPartners;
	private String partnersName;
	private String role;
	private String nationality;
	private String licenseNum;
	private Date expiryDate;
	private String status;
	private String contactNumber;
	private String emailId;
	private String remarks;
	private String establismentCard;
	private Date estCardExpiryDate;
	private boolean getAll;
	private int errorCode;
	private String errorMessage;
	
	public boolean isGetAll() {
		return getAll;
	}
	public void setGetAll(boolean getAll) {
		this.getAll = getAll;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public String getPartnersName() {
		return partnersName;
	}
	public void setPartnersName(String partnersName) {
		this.partnersName = partnersName;
	}
	public String getEstablismentCard() {
		return establismentCard;
	}
	public void setEstablismentCard(String establismentCard) {
		this.establismentCard = establismentCard;
	}
	public Date getEstCardExpiryDate() {
		return estCardExpiryDate;
	}
	public void setEstCardExpiryDate(Date estCardExpiryDate) {
		this.estCardExpiryDate = estCardExpiryDate;
	}
	public int getCompanyListId() {
		return companyListId;
	}
	public void setCompanyListId(int companyListId) {
		this.companyListId = companyListId;
	}
	public String getCompanyNameAndPartners() {
		return companyNameAndPartners;
	}
	public void setCompanyNameAndPartners(String companyNameAndPartners) {
		this.companyNameAndPartners = companyNameAndPartners;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public String getLicenseNum() {
		return licenseNum;
	}
	public void setLicenseNum(String licenseNum) {
		this.licenseNum = licenseNum;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public int getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	
	
}
