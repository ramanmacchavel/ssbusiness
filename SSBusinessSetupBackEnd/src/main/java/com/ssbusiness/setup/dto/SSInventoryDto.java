package com.ssbusiness.setup.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;

import com.ssbusiness.setup.entity.SSTicketList;

public class SSInventoryDto {

	private int ssInventoryId;
	private int categoryId;
	private Date purchaseDate;
	private String invoiceNo;
	private String remarks;
	private Date expiryDate;
	private int uploadedTotal;
	private int availableTicket;
	private int ticketType;
	private List<SSTicketList> ticketList = new ArrayList<SSTicketList>();
	private List<String> ticketNumberList = new ArrayList<String>();
	private String ticketNumber;
	private String sendTo;
	private boolean getAll;
	private boolean alphaNumeric;
	private int length;
	private int nofTickets;
	private float b2bPrice;
	private float b2cPrice;
	private int errorCode;
	private String errorMessage;
	
	public String getSendTo() {
		return sendTo;
	}
	public void setSendTo(String sendTo) {
		this.sendTo = sendTo;
	}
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
	public List<String> getTicketNumberList() {
		return ticketNumberList;
	}
	public void setTicketNumberList(List<String> ticketNumberList) {
		this.ticketNumberList = ticketNumberList;
	}
	public boolean isAlphaNumeric() {
		return alphaNumeric;
	}
	public void setAlphaNumeric(boolean alphaNumeric) {
		this.alphaNumeric = alphaNumeric;
	}
	public int getLength() {
		return length;
	}
	public void setLength(int length) {
		this.length = length;
	}
	public int getNofTickets() {
		return nofTickets;
	}
	public void setNofTickets(int nofTickets) {
		this.nofTickets = nofTickets;
	}
	public boolean isGetAll() {
		return getAll;
	}
	public void setGetAll(boolean getAll) {
		this.getAll = getAll;
	}
	public int getTicketType() {
		return ticketType;
	}
	public void setTicketType(int ticketType) {
		this.ticketType = ticketType;
	}
	public String getTicketNumber() {
		return ticketNumber;
	}
	public void setTicketNumber(String ticketNumber) {
		this.ticketNumber = ticketNumber;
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
	public int getSsInventoryId() {
		return ssInventoryId;
	}
	public void setSsInventoryId(int ssInventoryId) {
		this.ssInventoryId = ssInventoryId;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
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
	public List<SSTicketList> getTicketList() {
		return ticketList;
	}
	public void setTicketList(List<SSTicketList> ticketList) {
		this.ticketList = ticketList;
	}
	
	
}
