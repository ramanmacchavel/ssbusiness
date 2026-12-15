package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSInventory")
public class SSInventory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ssInventoryId", updatable = false, nullable = false)
	private int ssInventoryId;
	private int categoryId;
	private Date purchaseDate;
	private String invoiceNo;
	private Date expiryDate;
	private int uploadedTotal;
	private int availableTicket;
	private int ticketType;
	private String remarks;
	private float b2bPrice;
	private float b2cPrice;
	
	public float getB2bPrice() {
		return b2bPrice;
	}
	public void setB2bPrice(float b2bPrice) {
		this.b2bPrice = b2bPrice;
	}
	public float getB2cPrice() {
		return b2cPrice;
	}
	public void setB2cPrice(float b2cPrice) {
		this.b2cPrice = b2cPrice;
	}
	public int getTicketType() {
		return ticketType;
	}
	public void setTicketType(int ticketType) {
		this.ticketType = ticketType;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	public int getUploadedTotal() {
		return uploadedTotal;
	}
	public void setUploadedTotal(int uploadedTotal) {
		this.uploadedTotal = uploadedTotal;
	}
	public int getAvailableTicket() {
		return availableTicket;
	}
	public void setAvailableTicket(int availableTicket) {
		this.availableTicket = availableTicket;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public int getSsInventoryId() {
		return ssInventoryId;
	}
	public void setSsInventoryId(int ssInventoryId) {
		this.ssInventoryId = ssInventoryId;
	}
	public Date getPurchaseDate() {
		return purchaseDate;
	}
	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	
}
