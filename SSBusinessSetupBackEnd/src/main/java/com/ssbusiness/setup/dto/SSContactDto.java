package com.ssbusiness.setup.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;

import com.ssbusiness.setup.entity.ContactDetails;

public class SSContactDto {

	private int ssContactId;
	private int categoryId;
	private String companyName;
	private String contactPersonName;
	private String country;
	private String state;
	private String address;
	private String contactNumber;
	private String contactEmail;
	private List<ContactDetails> contactDetails = new ArrayList<ContactDetails>();
	private boolean getAll;
	private String groupId;
	private String remarks;
	private String additionalRemarks;
	private String cardFrontImage;
	private String cardBackImage;
	private int errCode;
	private String errMessage;
	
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
	public boolean isGetAll() {
		return getAll;
	}
	public void setGetAll(boolean getAll) {
		this.getAll = getAll;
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
	public List<ContactDetails> getContactDetails() {
		return contactDetails;
	}
	public void setContactDetails(List<ContactDetails> contactDetails) {
		this.contactDetails = contactDetails;
	}
	
	
}
