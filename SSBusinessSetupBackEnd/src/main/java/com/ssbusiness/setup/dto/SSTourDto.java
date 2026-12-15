package com.ssbusiness.setup.dto;

import java.sql.Date;

public class SSTourDto {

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
	private int errCode;
	private String errMessage;
	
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
	public int getErrCode() {
		return errCode;
	}
	public void setErrCode(int errCode) {
		this.errCode = errCode;
	}
	public String getErrMessage() {
		return errMessage;
	}
	public void setErrMessage(String errMessage) {
		this.errMessage = errMessage;
	}
	
	
}
