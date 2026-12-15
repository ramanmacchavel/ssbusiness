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
@Table(name = "TourEnquiryItinerary")
public class TourEnquiryItinerary {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tourEnquiryItineraryId", updatable = false, nullable = false)
	private int tourEnquiryItineraryId;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(
			name = "tourEnquiryId",
			nullable = false,
			foreignKey = @ForeignKey(name = "FK_TourEnquiryItinerary_TourEnquiry"))
	private TourEnquiry tourEnquiry;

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
	
	public int getTourEnquiryItineraryId() {
		return tourEnquiryItineraryId;
	}
	public void setTourEnquiryItineraryId(int tourEnquiryItineraryId) {
		this.tourEnquiryItineraryId = tourEnquiryItineraryId;
	}

	public TourEnquiry getTourEnquiry() {
		return tourEnquiry;
	}

	public void setTourEnquiry(TourEnquiry tourEnquiry) {
		this.tourEnquiry = tourEnquiry;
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
