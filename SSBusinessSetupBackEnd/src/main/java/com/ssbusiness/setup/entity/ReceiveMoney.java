package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ReceiveMoney")
public class ReceiveMoney {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "receiveMoneyId", updatable = false, nullable = false)
	private int receiveMoneyId;
	private int categoryId;
	private int userId;
	private int receivedAs;				// 1 - Direct Payment, 2 - Pre Payment, 3 - Over Payment
	private String receivedFrom;
	private Date receivedOn;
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
	public int getReceiveMoneyId() {
		return receiveMoneyId;
	}
	public void setReceiveMoneyId(int receiveMoneyId) {
		this.receiveMoneyId = receiveMoneyId;
	}
	public int getReceivedAs() {
		return receivedAs;
	}
	public void setReceivedAs(int receivedAs) {
		this.receivedAs = receivedAs;
	}
	public String getReceivedFrom() {
		return receivedFrom;
	}
	public void setReceivedFrom(String receivedFrom) {
		this.receivedFrom = receivedFrom;
	}
	public Date getReceivedOn() {
		return receivedOn;
	}
	public void setReceivedOn(Date receivedOn) {
		this.receivedOn = receivedOn;
	}
	public String getReference() {
		return reference;
	}
	public void setReference(String reference) {
		this.reference = reference;
	}
	@Override
	public String toString() {
		return "ReceiveMoney [receiveMoneyId=" + receiveMoneyId + ", categoryId=" + categoryId + ", userId=" + userId
				+ ", receivedAs=" + receivedAs + ", receivedFrom=" + receivedFrom + ", receivedOn=" + receivedOn
				+ ", reference=" + reference + ", amountsAre=" + amountsAre + ", totalAmount=" + totalAmount
				+ ", getCategoryId()=" + getCategoryId() + ", getTotalAmount()=" + getTotalAmount() + ", getUserId()="
				+ getUserId() + ", getAmountsAre()=" + getAmountsAre() + ", getReceiveMoneyId()=" + getReceiveMoneyId()
				+ ", getReceivedAs()=" + getReceivedAs() + ", getReceivedFrom()=" + getReceivedFrom()
				+ ", getReceivedOn()=" + getReceivedOn() + ", getReference()=" + getReference() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	
}
