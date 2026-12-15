package com.ssbusiness.setup.entity;

import java.sql.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "DailyWork")
public class DailyWork {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "dailyWorkId", updatable = false, nullable = false)
	private int dailyWorkId;
	private int workCategory;
	private String forWork;
	private String forWorkType;
	private String toOrBy;
	private Date workDate;
	private int userId;
	private float totalAmount;
	@Column(nullable = true)
	private boolean topUp;
	private String paymentMode;
	private String note;
	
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
	public String getRemarks() {
		return note;
	}
	public void setRemarks(String remarks) {
		note = remarks;
	}
	public int getWorkCategory() {
		return workCategory;
	}
	public void setWorkCategory(int workCategory) {
		this.workCategory = workCategory;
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
