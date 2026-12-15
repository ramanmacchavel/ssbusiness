package com.ssbusiness.setup.dto;

import java.sql.Date;

public class SSVisaDto {

	private int ssVisaId;
	private int visaTypeNumber;
	private int userId;
	private int visaCategoryId;
	private int serialNumber;
	private String srNumber;
	private Date applicationDate;
	private String applicationNumber;
	private String applicantName;
	private String passportNumber;
	private Date passportExpiry;
	private String nationality;
	private String id;
	private String visaType;
	private String status;
	private String customerName;
	private float visaCost;
	private String invoice;
	private String remarks;
	private String visaCategory;
	private boolean filterByDate;
	private Date startDate;
	private Date endDate;
	private boolean getAll;
	private int errCode;
	private String errMessage;
	
	public int getVisaTypeNumber() {
		return visaTypeNumber;
	}
	public void setVisaTypeNumber(int visaTypeNumber) {
		this.visaTypeNumber = visaTypeNumber;
	}
	public Date getPassportExpiry() {
		return passportExpiry;
	}
	public void setPassportExpiry(Date passportExpiry) {
		this.passportExpiry = passportExpiry;
	}
	public boolean isGetAll() {
		return getAll;
	}
	public void setGetAll(boolean getAll) {
		this.getAll = getAll;
	}
	public boolean isFilterByDate() {
		return filterByDate;
	}
	public void setFilterByDate(boolean filterByDate) {
		this.filterByDate = filterByDate;
	}
	public Date getStartDate() {
		return startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	public Date getEndDate() {
		return endDate;
	}
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
	public int getSerialNumber() {
		return serialNumber;
	}
	public void setSerialNumber(int serialNumber) {
		this.serialNumber = serialNumber;
	}
	public int getVisaCategoryId() {
		return visaCategoryId;
	}
	public void setVisaCategoryId(int visaCategoryId) {
		this.visaCategoryId = visaCategoryId;
	}
	public String getVisaCategory() {
		return visaCategory;
	}
	public void setVisaCategory(String visaCategory) {
		this.visaCategory = visaCategory;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getPassportNumber() {
		return passportNumber;
	}
	public void setPassportNumber(String passportNumber) {
		this.passportNumber = passportNumber;
	}
	public int getSsVisaId() {
		return ssVisaId;
	}
	public void setSsVisaId(int ssVisaId) {
		this.ssVisaId = ssVisaId;
	}
	public String getSrNumber() {
		return srNumber;
	}
	public void setSrNumber(String srNumber) {
		this.srNumber = srNumber;
	}
	public Date getApplicationDate() {
		return applicationDate;
	}
	public void setApplicationDate(Date applicationDate) {
		this.applicationDate = applicationDate;
	}
	public String getApplicationNumber() {
		return applicationNumber;
	}
	public void setApplicationNumber(String applicationNumber) {
		this.applicationNumber = applicationNumber;
	}
	public String getApplicantName() {
		return applicantName;
	}
	public void setApplicantName(String applicantName) {
		this.applicantName = applicantName;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getVisaType() {
		return visaType;
	}
	public void setVisaType(String visaType) {
		this.visaType = visaType;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public float getVisaCost() {
		return visaCost;
	}
	public void setVisaCost(float visaCost) {
		this.visaCost = visaCost;
	}
	public String getInvoice() {
		return invoice;
	}
	public void setInvoice(String invoice) {
		this.invoice = invoice;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
