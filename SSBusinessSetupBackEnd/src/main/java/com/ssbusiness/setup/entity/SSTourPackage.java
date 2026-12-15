package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSTourPackage")
public class SSTourPackage {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ssTourPackageId", updatable = false, nullable = false)
	private int ssTourPackageId;
	private Date tourDate;
	private String invoiceNumber;
	private String customerName;
	private String phoneNumber;
	private String roomType;
	private int nofDays;
	private int nofAdult;
	private int nofChild;
	private float tourCost;
	
	public int getSsTourPackageId() {
		return ssTourPackageId;
	}
	public void setSsTourPackageId(int ssTourPackageId) {
		this.ssTourPackageId = ssTourPackageId;
	}
	public Date getTourDate() {
		return tourDate;
	}
	public void setTourDate(Date tourDate) {
		this.tourDate = tourDate;
	}
	public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getRoomType() {
		return roomType;
	}
	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}
	public int getNofDays() {
		return nofDays;
	}
	public void setNofDays(int nofDays) {
		this.nofDays = nofDays;
	}
	public int getNofAdult() {
		return nofAdult;
	}
	public void setNofAdult(int nofAdult) {
		this.nofAdult = nofAdult;
	}
	public int getNofChild() {
		return nofChild;
	}
	public void setNofChild(int nofChild) {
		this.nofChild = nofChild;
	}
	public float getTourCost() {
		return tourCost;
	}
	public void setTourCost(float tourCost) {
		this.tourCost = tourCost;
	}
	
	
}
