package com.ssbusiness.setup.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class TourEnquiryViewDto {

	private int tourEnquiryId;
	private int tourDetailId;
	private Date enquiryDate;
	private String agentName;
	private int status;
	private int nofDays;
	private String country;
	private String city;
	private boolean includingFlight;
	private boolean includingHotel;
	private int nofAdult;
	private int nofChild;
	private int nofInfant;
	private Date travelDate;
	private float totalAmount;
	private List<TourEnquiryItineraryItemDto> itineraries = new ArrayList<>();

	public int getTourEnquiryId() {
		return tourEnquiryId;
	}

	public void setTourEnquiryId(int tourEnquiryId) {
		this.tourEnquiryId = tourEnquiryId;
	}

	public int getTourDetailId() {
		return tourDetailId;
	}

	public void setTourDetailId(int tourDetailId) {
		this.tourDetailId = tourDetailId;
	}

	public Date getEnquiryDate() {
		return enquiryDate;
	}

	public void setEnquiryDate(Date enquiryDate) {
		this.enquiryDate = enquiryDate;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getNofDays() {
		return nofDays;
	}

	public void setNofDays(int nofDays) {
		this.nofDays = nofDays;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public boolean isIncludingFlight() {
		return includingFlight;
	}

	public void setIncludingFlight(boolean includingFlight) {
		this.includingFlight = includingFlight;
	}

	public boolean isIncludingHotel() {
		return includingHotel;
	}

	public void setIncludingHotel(boolean includingHotel) {
		this.includingHotel = includingHotel;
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

	public int getNofInfant() {
		return nofInfant;
	}

	public void setNofInfant(int nofInfant) {
		this.nofInfant = nofInfant;
	}

	public Date getTravelDate() {
		return travelDate;
	}

	public void setTravelDate(Date travelDate) {
		this.travelDate = travelDate;
	}

	public float getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
	}

	public List<TourEnquiryItineraryItemDto> getItineraries() {
		return itineraries;
	}

	public void setItineraries(List<TourEnquiryItineraryItemDto> itineraries) {
		this.itineraries = itineraries;
	}

	public static class TourEnquiryItineraryItemDto {
		private int tourEnquiryItineraryId;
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
}
