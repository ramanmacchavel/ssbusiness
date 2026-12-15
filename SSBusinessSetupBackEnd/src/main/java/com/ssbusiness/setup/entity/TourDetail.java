package com.ssbusiness.setup.entity;

import java.util.ArrayList;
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
@Table(name = "TourDetail")
@JsonIgnoreProperties(value = {"itenaryDetails"}, allowSetters = true)
public class TourDetail {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tourDetailId", updatable = false, nullable = false)
	private int tourDetailId;
	private String tourName;
	private String tourCity;
	private String tourCountry;
	private String shortDesription;
	private int nofDays;
	private float actualPrice;
	private float offerPrice;

	
	@OneToMany(mappedBy = "tourDetail", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<TourItenaryDetail> itenaryDetails = new ArrayList<>();

	public int getTourDetailId() {
		return tourDetailId;
	}

	public void setTourDetailId(int tourDetailId) {
		this.tourDetailId = tourDetailId;
	}

	public List<TourItenaryDetail> getItenaryDetails() {
		return itenaryDetails;
	}

	public void setItenaryDetails(List<TourItenaryDetail> itenaryDetails) {
		List<TourItenaryDetail> incoming = itenaryDetails == null ? new ArrayList<>() : new ArrayList<>(itenaryDetails);
		this.itenaryDetails.clear();
		if (incoming != null) {
			for (TourItenaryDetail row : incoming) {
				addItenaryDetail(row);
			}
		}
	}

	public void addItenaryDetail(TourItenaryDetail itenaryDetail) {
		itenaryDetails.add(itenaryDetail);
		itenaryDetail.setTourDetail(this);
	}

	public void removeItenaryDetail(TourItenaryDetail itenaryDetail) {
		itenaryDetails.remove(itenaryDetail);
		itenaryDetail.setTourDetail(null);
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
	
	
}
