package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "WorkDetails")
public class WorkDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "workDetailsId", updatable = false, nullable = false)
	private int workDetailsId;
	private int dailyWorkId;
	private int workCategory;
	private String item;
	private String description;
	private int quantity;
	private float unitPrice;
	private String category;
	private int purchaseOrSale;     // 1 - purchase 2 - Sale
	@Column(nullable = false)
	private String amount = "0";
	private float discount;
	private float discountPer;
	private float finalAmount;
	private float totalBalance;
	private String remarks;
	
	public float getDiscountPer() {
		return discountPer;
	}
	public void setDiscountPer(float discountPer) {
		this.discountPer = discountPer;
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
	public int getWorkDetailsId() {
		return workDetailsId;
	}
	public void setWorkDetailsId(int workDetailsId) {
		this.workDetailsId = workDetailsId;
	}
	public int getDailyWorkId() {
		return dailyWorkId;
	}
	public void setDailyWorkId(int dailyWorkId) {
		this.dailyWorkId = dailyWorkId;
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
	public String getAmount() {
		return amount == null ? "0" : amount;
	}
	public void setAmount(String amount) {
		this.amount = (amount == null || amount.isEmpty()) ? "0" : amount;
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
