package com.ssbusiness.setup.dto;

import java.util.Date;

public class DailyWorkReportDto {

	private int dailyWorkId;
	private String forWork;
	private String forWorkType;
	private String toOrBy;
	private Date workDate;
	private int userId;
	private int workDetailsId;
	private String item;
	private String description;
	private int quantity;
	private float unitPrice;
	private String category;
	private int purchaseOrSale;     // 1 - purchase 2 - Sale
	private float amount;
	private float discount;
	private float finalAmount;
	private float totalAmount;
	private Date startDate;
	private Date endDate;
	private int errorCode;
	private String errorMessage;
	
	public float getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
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
	public int getDailyWorkId() {
		return dailyWorkId;
	}
	public void setDailyWorkId(int dailyWorkId) {
		this.dailyWorkId = dailyWorkId;
	}
	public String getForWork() {
		return forWork;
	}
	public void setForWork(String forWork) {
		this.forWork = forWork;
	}
	public String getForWorkType() {
		return forWorkType;
	}
	public void setForWorkType(String forWorkType) {
		this.forWorkType = forWorkType;
	}
	public String getToOrBy() {
		return toOrBy;
	}
	public void setToOrBy(String toOrBy) {
		this.toOrBy = toOrBy;
	}
	public Date getWorkDate() {
		return workDate;
	}
	public void setWorkDate(Date workDate) {
		this.workDate = workDate;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getWorkDetailsId() {
		return workDetailsId;
	}
	public void setWorkDetailsId(int workDetailsId) {
		this.workDetailsId = workDetailsId;
	}
	public String getItem() {
		return item;
	}
	public void setItem(String item) {
		this.item = item;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public float getUnitPrice() {
		return unitPrice;
	}
	public void setUnitPrice(float unitPrice) {
		this.unitPrice = unitPrice;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public int getPurchaseOrSale() {
		return purchaseOrSale;
	}
	public void setPurchaseOrSale(int purchaseOrSale) {
		this.purchaseOrSale = purchaseOrSale;
	}
	public float getAmount() {
		return amount;
	}
	public void setAmount(float amount) {
		this.amount = amount;
	}
	public float getDiscount() {
		return discount;
	}
	public void setDiscount(float discount) {
		this.discount = discount;
	}
	public float getFinalAmount() {
		return finalAmount;
	}
	public void setFinalAmount(float finalAmount) {
		this.finalAmount = finalAmount;
	}
	
	
}
