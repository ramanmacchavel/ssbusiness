package com.ssbusiness.setup.dto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.ssbusiness.setup.entity.WorkDetails;

public class DailyWorkDto {

	private int dailyWorkId;
	private int workCategory;
	private String forWork;
	private String forWorkType;
	private String toOrBy;
	private Date workDate;
	private int userId;
	private List<WorkDetails> workDetailsList = new ArrayList<WorkDetails>();
	private float totalAmount;
	private float totalBalance;
	private String remarks;
	private boolean topUp;
	private String paymentMode;
	private String note;
	private boolean getAll;
	private boolean dateFilter;
	private Date startDate;
	private Date endDate;
	private int errCode;
	private String errMessage;
	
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
	public boolean isTopUp() {
		return topUp;
	}
	public void setTopUp(boolean topUp) {
		this.topUp = topUp;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public String getNote() {
		return note;
	}
	public void setNote(String note) {
		this.note = note;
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

	public int getWorkCategory() {
		return workCategory;
	}
	public void setWorkCategory(int workCategory) {
		this.workCategory = workCategory;
	}
	public float getTotalBalance() {
		return totalBalance;
	}
	public void setTotalBalance(float totalBalance) {
		this.totalBalance = totalBalance;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public float getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getForWorkType() {
		return forWorkType;
	}
	public void setForWorkType(String forWorkType) {
		this.forWorkType = forWorkType;
	}
	public List<WorkDetails> getWorkDetailsList() {
		return workDetailsList;
	}
	public void setWorkDetailsList(List<WorkDetails> workDetailsList) {
		this.workDetailsList = workDetailsList;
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

	
}
