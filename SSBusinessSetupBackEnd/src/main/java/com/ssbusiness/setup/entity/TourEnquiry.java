package com.ssbusiness.setup.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "TourEnquiry")
@JsonIgnoreProperties(value = {"itineraries"}, allowSetters = true)
public class TourEnquiry {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tourEnquiryId", updatable = false, nullable = false)
	private int tourEnquiryId;
	private int tourDetailId;
	private Date enquiryDate;
	private String agentName;
	private int status;					// 1 - Open, 2 - On Progress, 3 - Confirmed, 4 - Cancelled
	private Date followUpDate;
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

	@OneToMany(mappedBy = "tourEnquiry", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<TourEnquiryItinerary> itineraries = new ArrayList<>();

	public Date getFollowUpDate() {
		return followUpDate;
	}
	public void setFollowUpDate(Date followUpDate) {
		this.followUpDate = followUpDate;
	}
	public int getTourDetailId() {
		return tourDetailId;
	}
	public void setTourDetailId(int tourDetailId) {
		this.tourDetailId = tourDetailId;
	}
	public int getTourEnquiryId() {
		return tourEnquiryId;
	}
	public void setTourEnquiryId(int tourEnquiryId) {
		this.tourEnquiryId = tourEnquiryId;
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

	public List<TourEnquiryItinerary> getItineraries() {
		return itineraries;
	}

	public void setItineraries(List<TourEnquiryItinerary> itineraries) {
		List<TourEnquiryItinerary> incoming = itineraries == null ? new ArrayList<>() : new ArrayList<>(itineraries);
		this.itineraries.clear();
		if (incoming != null) {
			for (TourEnquiryItinerary row : incoming) {
				addItinerary(row);
			}
		}
	}

	public void addItinerary(TourEnquiryItinerary itinerary) {
		itineraries.add(itinerary);
		itinerary.setTourEnquiry(this);
	}

	public void removeItinerary(TourEnquiryItinerary itinerary) {
		itineraries.remove(itinerary);
		itinerary.setTourEnquiry(null);
	}
}
