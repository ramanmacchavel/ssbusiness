package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSItemDetail")
public class SSItemDetail {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "itemDetailId", updatable = false, nullable = false)
	private int itemDetailId;
	private int itemCategory; 			// 1 - SSInvoice, 2 - ReceiveMoney, 3 - SpentMoney
	private int itemCategoryId;
	private String itemName;
	private String itemDescription;
	private int itemQty;
	private String currency;
	private float unitPrice;
	private float disPer;
	private String acccount;
	private float taxRate;
	private String region;
	private float amount;
	

	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public float getDisPer() {
		return disPer;
	}
	public void setDisPer(float disPer) {
		this.disPer = disPer;
	}
	public int getItemDetailId() {
		return itemDetailId;
	}
	public void setItemDetailId(int itemDetailId) {
		this.itemDetailId = itemDetailId;
	}
	public int getItemCategory() {
		return itemCategory;
	}
	public void setItemCategory(int itemCategory) {
		this.itemCategory = itemCategory;
	}
	public int getItemCategoryId() {
		return itemCategoryId;
	}
	public void setItemCategoryId(int itemCategoryId) {
		this.itemCategoryId = itemCategoryId;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getItemDescription() {
		return itemDescription;
	}
	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}
	public int getItemQty() {
		return itemQty;
	}
	public void setItemQty(int itemQty) {
		this.itemQty = itemQty;
	}
	public float getUnitPrice() {
		return unitPrice;
	}
	public void setUnitPrice(float unitPrice) {
		this.unitPrice = unitPrice;
	}
	public String getAcccount() {
		return acccount;
	}
	public void setAcccount(String acccount) {
		this.acccount = acccount;
	}
	public float getTaxRate() {
		return taxRate;
	}
	public void setTaxRate(float taxRate) {
		this.taxRate = taxRate;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public float getAmount() {
		return amount;
	}
	public void setAmount(float amount) {
		this.amount = amount;
	}
	@Override
	public String toString() {
		return "SSItemDetail [itemDetailId=" + itemDetailId + ", itemCategory=" + itemCategory + ", itemCategoryId="
				+ itemCategoryId + ", itemName=" + itemName + ", itemDescription=" + itemDescription + ", itemQty="
				+ itemQty + ", currency=" + currency + ", unitPrice=" + unitPrice + ", disPer=" + disPer + ", acccount="
				+ acccount + ", taxRate=" + taxRate + ", region=" + region + ", amount=" + amount + ", getCurrency()="
				+ getCurrency() + ", getDisPer()=" + getDisPer() + ", getItemDetailId()=" + getItemDetailId()
				+ ", getItemCategory()=" + getItemCategory() + ", getItemCategoryId()=" + getItemCategoryId()
				+ ", getItemName()=" + getItemName() + ", getItemDescription()=" + getItemDescription()
				+ ", getItemQty()=" + getItemQty() + ", getUnitPrice()=" + getUnitPrice() + ", getAcccount()="
				+ getAcccount() + ", getTaxRate()=" + getTaxRate() + ", getRegion()=" + getRegion() + ", getAmount()="
				+ getAmount() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	
	
}
