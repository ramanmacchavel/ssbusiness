package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSTour")
public class SSTour {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ssTourId", updatable = false, nullable = false)
	private int ssTourId;
	private int tourDriverId;
	private int tourVehicleId;
	private String tourName;
	private String tourDescription;
	private Date startDate;
	private Date endDate;
	private String startingKms;
	private String endingKms;
	private String customerName;
	private String customerNumber;
	private String pickupLocation;
	
	public int getSsTourId() {
		return ssTourId;
	}
	public void setSsTourId(int ssTourId) {
		this.ssTourId = ssTourId;
	}
	public int getTourDriverId() {
		return tourDriverId;
	}
	public void setTourDriverId(int tourDriverId) {
		this.tourDriverId = tourDriverId;
	}
	public int getTourVehicleId() {
		return tourVehicleId;
	}
	public void setTourVehicleId(int tourVehicleId) {
		this.tourVehicleId = tourVehicleId;
	}
	public String getTourName() {
		return tourName;
	}
	public void setTourName(String tourName) {
		this.tourName = tourName;
	}
	public String getTourDescription() {
		return tourDescription;
	}
	public void setTourDescription(String tourDescription) {
		this.tourDescription = tourDescription;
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
	public String getStartingKms() {
		return startingKms;
	}
	public void setStartingKms(String startingKms) {
		this.startingKms = startingKms;
	}
	public String getEndingKms() {
		return endingKms;
	}
	public void setEndingKms(String endingKms) {
		this.endingKms = endingKms;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerNumber() {
		return customerNumber;
	}
	public void setCustomerNumber(String customerNumber) {
		this.customerNumber = customerNumber;
	}
	public String getPickupLocation() {
		return pickupLocation;
	}
	public void setPickupLocation(String pickupLocation) {
		this.pickupLocation = pickupLocation;
	}
	
	
	
}
