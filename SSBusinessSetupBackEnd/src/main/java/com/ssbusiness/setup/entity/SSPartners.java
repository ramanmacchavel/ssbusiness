package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSPartners")
public class SSPartners {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "partnerId", updatable = false, nullable = false)
	private int partnerId;
	private int companyId;
	private String partnerName;
	private float partnerPercentage;
	private int partnerFileId;
	private String partnerPosition;
	private String nationality;
	private String relatedInformation;
	
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public int getPartnerFileId() {
		return partnerFileId;
	}
	public void setPartnerFileId(int partnerFileId) {
		this.partnerFileId = partnerFileId;
	}
	public int getCompanyId() {
		return companyId;
	}
	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}
	public int getPartnerId() {
		return partnerId;
	}
	public void setPartnerId(int partnerId) {
		this.partnerId = partnerId;
	}
	public String getPartnerName() {
		return partnerName;
	}
	public void setPartnerName(String partnerName) {
		this.partnerName = partnerName;
	}
	public float getPartnerPercentage() {
		return partnerPercentage;
	}
	public void setPartnerPercentage(float partnerPercentage) {
		this.partnerPercentage = partnerPercentage;
	}
	public String getPartnerPosition() {
		return partnerPosition;
	}
	public void setPartnerPosition(String partnerPosition) {
		this.partnerPosition = partnerPosition;
	}
	public String getRelatedInformation() {
		return relatedInformation;
	}
	public void setRelatedInformation(String relatedInformation) {
		this.relatedInformation = relatedInformation;
	}
	
	
}
