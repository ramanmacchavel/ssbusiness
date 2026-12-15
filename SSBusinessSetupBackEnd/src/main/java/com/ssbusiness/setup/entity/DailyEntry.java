package com.ssbusiness.setup.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "DailyEntry")
public class DailyEntry {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "dailyEntryId", updatable = false, nullable = false)
	private int dailyEntryId;
	private Date entryDate;
	private int companyNameId;
	private int categoryId;
	private String companyName;
	private String description;
	private int ticketType;
	private int paymentRecievedBank;
	private float amount;
	private String remarks;
	private String fileUpload;
	
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public int getDailyEntryId() {
		return dailyEntryId;
	}
	public void setDailyEntryId(int dailyEntryId) {
		this.dailyEntryId = dailyEntryId;
	}
	public Date getEntryDate() {
		return entryDate;
	}
	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}
	public int getCompanyNameId() {
		return companyNameId;
	}
	public void setCompanyNameId(int companyNameId) {
		this.companyNameId = companyNameId;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getTicketType() {
		return ticketType;
	}
	public void setTicketType(int ticketType) {
		this.ticketType = ticketType;
	}
	public int getPaymentRecievedBank() {
		return paymentRecievedBank;
	}
	public void setPaymentRecievedBank(int paymentRecievedBank) {
		this.paymentRecievedBank = paymentRecievedBank;
	}
	public float getAmount() {
		return amount;
	}
	public void setAmount(float amount) {
		this.amount = amount;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getFileUpload() {
		return fileUpload;
	}
	public void setFileUpload(String fileUpload) {
		this.fileUpload = fileUpload;
	}
	
	
	
}
