package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSTourInvoice")
public class SSTourInvoice {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ssTourInvoiceId", updatable = false, nullable = false)
	private int ssTourInvoiceId;
	private int categoryId;
	private int userId;
	private String invoiceName;
	private String customerContact;
	private Date invoiceDate;
	private String invoiceNumber;
	private String driverName;
	private String driverNumber;
	private String tourOperator;
	private int hotelName;
	private float total;
	
	public float getTotal() {
		return total;
	}
	public void setTotal(float total) {
		this.total = total;
	}
	public int getSsTourInvoiceId() {
		return ssTourInvoiceId;
	}
	public void setSsTourInvoiceId(int ssTourInvoiceId) {
		this.ssTourInvoiceId = ssTourInvoiceId;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getInvoiceName() {
		return invoiceName;
	}
	public void setInvoiceName(String invoiceName) {
		this.invoiceName = invoiceName;
	}
	public String getCustomerContact() {
		return customerContact;
	}
	public void setCustomerContact(String customerContact) {
		this.customerContact = customerContact;
	}
	public Date getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	public String getDriverName() {
		return driverName;
	}
	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}
	public String getDriverNumber() {
		return driverNumber;
	}
	public void setDriverNumber(String driverNumber) {
		this.driverNumber = driverNumber;
	}
	public String getTourOperator() {
		return tourOperator;
	}
	public void setTourOperator(String tourOperator) {
		this.tourOperator = tourOperator;
	}
	public int getHotelName() {
		return hotelName;
	}
	public void setHotelName(int hotelName) {
		this.hotelName = hotelName;
	}
	
	
}
