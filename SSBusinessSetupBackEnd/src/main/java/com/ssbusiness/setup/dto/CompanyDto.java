package com.ssbusiness.setup.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.ssbusiness.setup.entity.SSEmployee;
import com.ssbusiness.setup.entity.SSFileStorage;
import com.ssbusiness.setup.entity.SSPartners;

public class CompanyDto {

	private int companyId;
	private int userId;
	private String companyName;
	private String status;
	private String activities;
	private String typeOfCompany;
	private String ownerOrPartner;
	private String companyContact;
	private String establismentCardNo;
	private Date establismentCardExp;
	private Date licenseExp;
	private String licenseNumber;
	private String eMailId;
	private String additionalRemarks;
	private List<SSFileStorage> filesList= new ArrayList<SSFileStorage>();
	private List<SSPartners> partnerList= new ArrayList<SSPartners>();
	private List<SSEmployee> employeeList= new ArrayList<SSEmployee>();
	private int errCode;
	private String errString;
	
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
	public List<SSPartners> getPartnerList() {
		return partnerList;
	}
	public void setPartnerList(List<SSPartners> partnerList) {
		this.partnerList = partnerList;
	}
	public List<SSEmployee> getEmployeeList() {
		return employeeList;
	}
	public void setEmployeeList(List<SSEmployee> employeeList) {
		this.employeeList = employeeList;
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
	public List<SSFileStorage> getFilesList() {
		return filesList;
	}
	public void setFilesList(List<SSFileStorage> filesList) {
		this.filesList = filesList;
	}
	public int getErrCode() {
		return errCode;
	}
	public void setErrCode(int errCode) {
		this.errCode = errCode;
	}
	public String getErrString() {
		return errString;
	}
	public void setErrString(String errString) {
		this.errString = errString;
	}
	


	
}
