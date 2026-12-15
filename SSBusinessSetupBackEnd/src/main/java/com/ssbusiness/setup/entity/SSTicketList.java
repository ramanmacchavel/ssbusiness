package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSTicketList")
public class SSTicketList {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "SSTicketListId", updatable = false, nullable = false)
	private int ssTicketListId;
	private int ssInventoryId;
	private int ordinal;
	private String ticketNumber;
	private String adultOrChild;
	private Date uploadedDate;
	private Date recievedDate;
	@Column(nullable = true)
	private boolean uploaded;
	private Date expiryDate;
	private String remarks;
	private String sendTo;
	
	public String getSendTo() {
		return sendTo;
	}
	public void setSendTo(String sendTo) {
		this.sendTo = sendTo;
	}
	public boolean isUploaded() {
		return uploaded;
	}
	public void setUploaded(boolean uploaded) {
		this.uploaded = uploaded;
	}
	public String getTicketNumber() {
		return ticketNumber;
	}
	public void setTicketNumber(String ticketNumber) {
		this.ticketNumber = ticketNumber;
	}
	public int getSsInventoryId() {
		return ssInventoryId;
	}
	public void setSsInventoryId(int ssInventoryId) {
		this.ssInventoryId = ssInventoryId;
	}
	public int getSsTicketListId() {
		return ssTicketListId;
	}
	public void setSsTicketListId(int ssTicketListId) {
		this.ssTicketListId = ssTicketListId;
	}
	public int getOrdinal() {
		return ordinal;
	}
	public void setOrdinal(int ordinal) {
		this.ordinal = ordinal;
	}
	public String getAdultOrChild() {
		return adultOrChild;
	}
	public void setAdultOrChild(String adultOrChild) {
		this.adultOrChild = adultOrChild;
	}
	public Date getUploadedDate() {
		return uploadedDate;
	}
	public void setUploadedDate(Date uploadedDate) {
		this.uploadedDate = uploadedDate;
	}
	public Date getRecievedDate() {
		return recievedDate;
	}
	public void setRecievedDate(Date recievedDate) {
		this.recievedDate = recievedDate;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	
}
