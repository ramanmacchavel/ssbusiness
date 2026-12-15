package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSTourAttraction")
public class SSTourAttraction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ssTourAttractionId", updatable = false, nullable = false)
	private int ssTourAttractionId;
	private int ssTourItenaryId;
	private String travelTime;
	private int attractionId;
	private int quantity;
	private float price;
	private int transType;
	private String guideName;
	private float guideCharge;
	
	public int getSsTourAttractionId() {
		return ssTourAttractionId;
	}
	public void setSsTourAttractionId(int ssTourAttractionId) {
		this.ssTourAttractionId = ssTourAttractionId;
	}
	public int getSsTourItenaryId() {
		return ssTourItenaryId;
	}
	public void setSsTourItenaryId(int ssTourItenaryId) {
		this.ssTourItenaryId = ssTourItenaryId;
	}
	public String getTravelTime() {
		return travelTime;
	}
	public void setTravelTime(String travelTime) {
		this.travelTime = travelTime;
	}
	public int getAttractionId() {
		return attractionId;
	}
	public void setAttractionId(int attractionId) {
		this.attractionId = attractionId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public int getTransType() {
		return transType;
	}
	public void setTransType(int transType) {
		this.transType = transType;
	}
	public String getGuideName() {
		return guideName;
	}
	public void setGuideName(String guideName) {
		this.guideName = guideName;
	}
	public float getGuideCharge() {
		return guideCharge;
	}
	public void setGuideCharge(float guideCharge) {
		this.guideCharge = guideCharge;
	}
	
}
