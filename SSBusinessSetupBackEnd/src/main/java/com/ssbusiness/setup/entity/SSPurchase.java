package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSPurchase")
public class SSPurchase {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "purchaseId", updatable = false, nullable = false)
	private int purchaseId;
	private int categoryId;
	private Date purchaseDate;
	private String buyerCompany;
	private String buyerAccountNumber;
	private String description;
	private String payCompany;
	private String bankName;
	private String chequeCopy;
	private Date chequePaymentDate;
	private Date debitDate;
	private float payment;
	private float toatl;
	private String remark;
	
	public String getChequeCopy() {
		return chequeCopy;
	}
	public void setChequeCopy(String chequeCopy) {
		this.chequeCopy = chequeCopy;
	}
	public String getBuyerAccountNumber() {
		return buyerAccountNumber;
	}
	public void setBuyerAccountNumber(String buyerAccountNumber) {
		this.buyerAccountNumber = buyerAccountNumber;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public int getPurchaseId() {
		return purchaseId;
	}
	public void setPurchaseId(int purchaseId) {
		this.purchaseId = purchaseId;
	}
	public Date getPurchaseDate() {
		return purchaseDate;
	}
	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}
	public String getBuyerCompany() {
		return buyerCompany;
	}
	public void setBuyerCompany(String buyerCompany) {
		this.buyerCompany = buyerCompany;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getPayCompany() {
		return payCompany;
	}
	public void setPayCompany(String payCompany) {
		this.payCompany = payCompany;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public Date getChequePaymentDate() {
		return chequePaymentDate;
	}
	public void setChequePaymentDate(Date chequePaymentDate) {
		this.chequePaymentDate = chequePaymentDate;
	}
	public Date getDebitDate() {
		return debitDate;
	}
	public void setDebitDate(Date debitDate) {
		this.debitDate = debitDate;
	}
	public float getPayment() {
		return payment;
	}
	public void setPayment(float payment) {
		this.payment = payment;
	}
	public float getToatl() {
		return toatl;
	}
	public void setToatl(float toatl) {
		this.toatl = toatl;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	
}
