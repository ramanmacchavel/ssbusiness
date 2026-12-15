package com.ssbusiness.setup.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.ssbusiness.setup.entity.SSTourAttraction;

public class SSTourItenaryDto {

	private int ssTourItenaryId;
	private int ssTourPackageId;
	private int dayOrdinal;
	private Date travelDate;
	private int service;
	private int driverId;
	private int vehicleId;
	private String pickupLocation;
	private String pickupTime;
	private String dropLocation;
	private String dropTime;
	private float cost;
	private int hotelName;
	private float totalCost;
	private List<SSTourAttraction> tourAttractionList = new ArrayList<SSTourAttraction>();
	
	public int getSsTourPackageId() {
		return ssTourPackageId;
	}
	public void setSsTourPackageId(int ssTourPackageId) {
		this.ssTourPackageId = ssTourPackageId;
	}
	public List<SSTourAttraction> getTourAttractionList() {
		return tourAttractionList;
	}
	public void setTourAttractionList(List<SSTourAttraction> tourAttractionList) {
		this.tourAttractionList = tourAttractionList;
	}
	public int getSsTourItenaryId() {
		return ssTourItenaryId;
	}
	public void setSsTourItenaryId(int ssTourItenaryId) {
		this.ssTourItenaryId = ssTourItenaryId;
	}
	public int getDayOrdinal() {
		return dayOrdinal;
	}
	public void setDayOrdinal(int dayOrdinal) {
		this.dayOrdinal = dayOrdinal;
	}
	public Date getTravelDate() {
		return travelDate;
	}
	public void setTravelDate(Date travelDate) {
		this.travelDate = travelDate;
	}
	public int getService() {
		return service;
	}
	public void setService(int service) {
		this.service = service;
	}
	public int getDriverId() {
		return driverId;
	}
	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}
	public int getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}
	public String getPickupLocation() {
		return pickupLocation;
	}
	public void setPickupLocation(String pickupLocation) {
		this.pickupLocation = pickupLocation;
	}
	public String getPickupTime() {
		return pickupTime;
	}
	public void setPickupTime(String pickupTime) {
		this.pickupTime = pickupTime;
	}
	public String getDropLocation() {
		return dropLocation;
	}
	public void setDropLocation(String dropLocation) {
		this.dropLocation = dropLocation;
	}
	public String getDropTime() {
		return dropTime;
	}
	public void setDropTime(String dropTime) {
		this.dropTime = dropTime;
	}
	public float getCost() {
		return cost;
	}
	public void setCost(float cost) {
		this.cost = cost;
	}
	public int getHotelName() {
		return hotelName;
	}
	public void setHotelName(int hotelName) {
		this.hotelName = hotelName;
	}
	public float getTotalCost() {
		return totalCost;
	}
	public void setTotalCost(float totalCost) {
		this.totalCost = totalCost;
	}
	
	
}
