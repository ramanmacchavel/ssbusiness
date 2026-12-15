package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "TourItenaryDetail")
public class TourItenaryDetail {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tourItenaryDetailId", updatable = false, nullable = false)
	private int tourItenaryDetailId;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(
			name = "tourDetailId",
			nullable = false,
			foreignKey = @ForeignKey(name = "FK_TourItenaryDetail_TourDetail"))
	private TourDetail tourDetail;

	private int dayOrdinal;
	private Date travelDate;
	private int service;		// 1 - Attraction, 2 - Restaurant, 3 - Others
	private int driverId;
	private int vehicleId;
	private String pickupLocation;
	private String pickupTime;
	private String dropLocation;
	private String dropTime;
	private float cost;
	private String hotelName;
	private float totalCost;
	
	public String getHotelName() {
		return hotelName;
	}
	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}
	public int getTourItenaryDetailId() {
		return tourItenaryDetailId;
	}
	public void setTourItenaryDetailId(int tourItenaryDetailId) {
		this.tourItenaryDetailId = tourItenaryDetailId;
	}
	public TourDetail getTourDetail() {
		return tourDetail;
	}
	public void setTourDetail(TourDetail tourDetail) {
		this.tourDetail = tourDetail;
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
	public float getTotalCost() {
		return totalCost;
	}
	public void setTotalCost(float totalCost) {
		this.totalCost = totalCost;
	}
	
	
}
