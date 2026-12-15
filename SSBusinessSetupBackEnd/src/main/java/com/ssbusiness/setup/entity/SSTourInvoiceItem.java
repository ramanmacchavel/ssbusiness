package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSTourInvoiceItem")
public class SSTourInvoiceItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ssTourInvoiceItemId", updatable = false, nullable = false)
	private int ssTourInvoiceItemId;
	private int ssTourInvoiceId;
	private Date itemDate;
	private int tourItem;
	private String custName;
	private String custNumber;
	private String reference;
	private int quantity;
	private float unitPrice;
	private String currency;
	private float amount;
	
	public int getSsTourInvoiceId() {
		return ssTourInvoiceId;
	}
	public void setSsTourInvoiceId(int ssTourInvoiceId) {
		this.ssTourInvoiceId = ssTourInvoiceId;
	}
	public int getSsTourInvoiceItemId() {
		return ssTourInvoiceItemId;
	}
	public void setSsTourInvoiceItemId(int ssTourInvoiceItemId) {
		this.ssTourInvoiceItemId = ssTourInvoiceItemId;
	}
	public Date getItemDate() {
		return itemDate;
	}
	public void setItemDate(Date itemDate) {
		this.itemDate = itemDate;
	}
	public int getTourItem() {
		return tourItem;
	}
	public void setTourItem(int tourItem) {
		this.tourItem = tourItem;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public String getCustNumber() {
		return custNumber;
	}
	public void setCustNumber(String custNumber) {
		this.custNumber = custNumber;
	}
	public String getReference() {
		return reference;
	}
	public void setReference(String reference) {
		this.reference = reference;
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
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public float getAmount() {
		return amount;
	}
	public void setAmount(float amount) {
		this.amount = amount;
	}
	
	
}
