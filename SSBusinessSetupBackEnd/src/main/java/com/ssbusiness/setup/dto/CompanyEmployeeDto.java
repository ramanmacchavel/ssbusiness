package com.ssbusiness.setup.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;

import com.ssbusiness.setup.entity.SSFileStorage;

public class CompanyEmployeeDto {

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
	private List<SSFileStorage> fileList = new ArrayList<SSFileStorage>();
	private boolean getAll;
	private String remarks;
	private int errCode;
	private String errMessage;
	
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public boolean isGetAll() {
		return getAll;
	}
	public void setGetAll(boolean getAll) {
		this.getAll = getAll;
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
	public List<SSFileStorage> getFileList() {
		return fileList;
	}
	public void setFileList(List<SSFileStorage> fileList) {
		this.fileList = fileList;
	}
	public int getErrCode() {
		return errCode;
	}
	public void setErrCode(int errCode) {
		this.errCode = errCode;
	}
	public String getErrMessage() {
		return errMessage;
	}
	public void setErrMessage(String errMessage) {
		this.errMessage = errMessage;
	}
	
	
}
