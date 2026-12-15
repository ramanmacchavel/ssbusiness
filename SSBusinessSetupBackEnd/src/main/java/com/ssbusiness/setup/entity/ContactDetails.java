package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ContactDetails")
public class ContactDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ssContactDetailsId", updatable = false, nullable = false)
	private int ssContactDetailsId;	
	private int contactType;				// 1 - Company, 2 - Contact
	private int typeId;
	private String contactName;
	private String contactNumber;
	private String contactEmail;
	
	public String getContacName() {
		return contactName;
	}
	public void setContacName(String contacName) {
		this.contactName = contacName;
	}
	public int getSsContactDetailsId() {
		return ssContactDetailsId;
	}
	public void setSsContactDetailsId(int ssContactDetailsId) {
		this.ssContactDetailsId = ssContactDetailsId;
	}
	public int getContactType() {
		return contactType;
	}
	public void setContactType(int contactType) {
		this.contactType = contactType;
	}
	public int getTypeId() {
		return typeId;
	}
	public void setTypeId(int typeId) {
		this.typeId = typeId;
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
	
	
	
}
