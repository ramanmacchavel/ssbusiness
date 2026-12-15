package com.ssbusiness.setup.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class TourDetailViewDto {

	private int tourDetailId;
	private String tourName;
	private String tourCity;
	private String tourCountry;
	private String shortDesription;
	private int nofDays;
	private float actualPrice;
	private float offerPrice;
	private List<TourItenaryItemDto> itenaryDetails = new ArrayList<>();

	public int getTourDetailId() {
		return tourDetailId;
	}

	public void setTourDetailId(int tourDetailId) {
		this.tourDetailId = tourDetailId;
	}

	public String getTourName() {
		return tourName;
	}

	public void setTourName(String tourName) {
		this.tourName = tourName;
	}

	public String getTourCity() {
		return tourCity;
	}

	public void setTourCity(String tourCity) {
		this.tourCity = tourCity;
	}

	public String getTourCountry() {
		return tourCountry;
	}

	public void setTourCountry(String tourCountry) {
		this.tourCountry = tourCountry;
	}

	public String getShortDesription() {
		return shortDesription;
	}

	public void setShortDesription(String shortDesription) {
		this.shortDesription = shortDesription;
	}

	public int getNofDays() {
		return nofDays;
	}

	public void setNofDays(int nofDays) {
		this.nofDays = nofDays;
	}

	public float getActualPrice() {
		return actualPrice;
	}

	public void setActualPrice(float actualPrice) {
		this.actualPrice = actualPrice;
	}

	public float getOfferPrice() {
		return offerPrice;
	}

	public void setOfferPrice(float offerPrice) {
		this.offerPrice = offerPrice;
	}

	public List<TourItenaryItemDto> getItenaryDetails() {
		return itenaryDetails;
	}

	public void setItenaryDetails(List<TourItenaryItemDto> itenaryDetails) {
		this.itenaryDetails = itenaryDetails;
	}

	public static class TourItenaryItemDto {
		private int tourItenaryDetailId;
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
		private String hotelName;
		private float totalCost;

		public int getTourItenaryDetailId() {
			return tourItenaryDetailId;
		}

		public void setTourItenaryDetailId(int tourItenaryDetailId) {
			this.tourItenaryDetailId = tourItenaryDetailId;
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

		public String getHotelName() {
			return hotelName;
		}

		public void setHotelName(String hotelName) {
			this.hotelName = hotelName;
		}

		public float getTotalCost() {
			return totalCost;
		}

		public void setTotalCost(float totalCost) {
			this.totalCost = totalCost;
		}
	}
}
