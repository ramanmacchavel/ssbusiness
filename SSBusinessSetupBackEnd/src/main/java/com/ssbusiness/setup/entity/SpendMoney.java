package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SpendMoney")
public class SpendMoney {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "spendMoneyId", updatable = false, nullable = false)
	private int spendMoneyId;
	private int categoryId;
	private int userId;
	private int spentAs;				// 1 - Direct Payment, 2 - Pre Payment, 3 - Over Payment
	private String spentPaymentAs;	
	private String spentTo;
	private Date spentDate;
	private String reference;
	private int amountsAre;				// 1 - Tax Exclusive, 2 - Tax Inclusive, 3 - No Tax
	private float totalAmount;
	private String fileReference;
	@Column(columnDefinition="TEXT")
	private String remarks;
	
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getAmountsAre() {
		return amountsAre;
	}
	public void setAmountsAre(int amountsAre) {
		this.amountsAre = amountsAre;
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
	
	
}
