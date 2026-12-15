package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "SSVisa")
public class SSVisa {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ssVisaId", updatable = false, nullable = false)
	private int ssVisaId;
	private int visaTypeNumber;
	@Column(nullable = true)
	private int userId;
	@Column(nullable = true)
	private int visaCategoryId;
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
	public int getVisaCategoryId() {
		return visaCategoryId;
	}
	public void setVisaCategoryId(int visaCategoryId) {
		this.visaCategoryId = visaCategoryId;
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
	
	
}
