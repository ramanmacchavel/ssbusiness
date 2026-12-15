package com.ssbusiness.setup.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;

import com.ssbusiness.setup.entity.SSFileStorage;
import com.ssbusiness.setup.entity.SSItemDetail;

public class SpendMoneyDto {

	private int spendMoneyId;
	private int categoryId;
	private int userId;
	private int spentAs;				// 1 - Direct Payment, 2 - Pre Payment, 3 - Over Payment
	private String spentPaymentAs;
	private String spentTo;
	private Date spentDate;
	private String reference;
	private int amountsAre;				// 1 - Tax Exclusive, 2 - Tax Inclusive, 3 - No Tax
	private List<SSItemDetail> itemList = new ArrayList<SSItemDetail>();
	private float totalAmount;
	private boolean getAll;
	private boolean dateFilter;
	private Date startDate;
	private Date endDate;
	private String fileReference;
	private List<SSFileStorage> fileList = new ArrayList<SSFileStorage>();
	private String remarks;
	private int errCode;
	private String errMessage;
	
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public List<SSFileStorage> getFileList() {
		return fileList;
	}
	public void setFileList(List<SSFileStorage> fileList) {
		this.fileList = fileList;
	}
	public String getFileReference() {
		return fileReference;
	}
	public void setFileReference(String fileReference) {
		this.fileReference = fileReference;
	}
	public String getSpentPaymentAs() {
		return spentPaymentAs;
	}
	public void setSpentPaymentAs(String spentPaymentAs) {
		this.spentPaymentAs = spentPaymentAs;
	}
	public boolean isDateFilter() {
		return dateFilter;
	}
	public void setDateFilter(boolean dateFilter) {
		this.dateFilter = dateFilter;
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
	public float getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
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
	public List<SSItemDetail> getItemList() {
		return itemList;
	}
	public void setItemList(List<SSItemDetail> itemList) {
		this.itemList = itemList;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getSpendMoneyId() {
		return spendMoneyId;
	}
	public void setSpendMoneyId(int spendMoneyId) {
		this.spendMoneyId = spendMoneyId;
	}
	public int getSpentAs() {
		return spentAs;
	}
	public void setSpentAs(int spentAs) {
		this.spentAs = spentAs;
	}
	public String getSpentTo() {
		return spentTo;
	}
	public void setSpentTo(String spentTo) {
		this.spentTo = spentTo;
	}
	public Date getSpentDate() {
		return spentDate;
	}
	public void setSpentDate(Date spentDate) {
		this.spentDate = spentDate;
	}
	public String getReference() {
		return reference;
	}
	public void setReference(String reference) {
		this.reference = reference;
	}
	public int getAmountsAre() {
		return amountsAre;
	}
	public void setAmountsAre(int amountsAre) {
		this.amountsAre = amountsAre;
	}
	
}
