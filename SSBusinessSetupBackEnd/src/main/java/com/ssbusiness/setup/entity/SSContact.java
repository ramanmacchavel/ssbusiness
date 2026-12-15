package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSContact")
public class SSContact {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ssContactId", updatable = false, nullable = false)
	private int ssContactId;
	private int categoryId;
	private String companyName;
	private String contactPersonName;
	private String country;
	private String state;
	private String address;
	private String contactNumber;
	private String contactEmail;
	private String groupId;
	private String remarks;
	@Column(columnDefinition="TEXT")
	private String additionalRemarks;
	private String cardFrontImage;
	private String cardBackImage;
	
	public String getCardFrontImage() {
		return cardFrontImage;
	}
	public void setCardFrontImage(String cardFrontImage) {
		this.cardFrontImage = cardFrontImage;
	}
	public String getCardBackImage() {
		return cardBackImage;
	}
	public void setCardBackImage(String cardBackImage) {
		this.cardBackImage = cardBackImage;
	}
	public String getAdditionalRemarks() {
		return additionalRemarks;
	}
	public void setAdditionalRemarks(String additionalRemarks) {
		this.additionalRemarks = additionalRemarks;
	}
	public String getGroupId() {
		return groupId;
	}
	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public String getContactEmail() {
		return contactEmail;
	}
	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public int getSsContactId() {
		return ssContactId;
	}
	public void setSsContactId(int ssContactId) {
		this.ssContactId = ssContactId;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getContactPersonName() {
		return contactPersonName;
	}
	public void setContactPersonName(String contactPersonName) {
		this.contactPersonName = contactPersonName;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	
}
