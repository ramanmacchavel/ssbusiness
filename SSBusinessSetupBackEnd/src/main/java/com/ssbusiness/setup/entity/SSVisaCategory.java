package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "SSVisaCategory", uniqueConstraints = { @UniqueConstraint(columnNames = { "visaCategory"}) })
public class SSVisaCategory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "visaCategoryId", updatable = false, nullable = false)
	private int visaCategoryId;
	private String visaCategory;
	private int visaTypeNumber;
	
	public int getVisaTypeNumber() {
		return visaTypeNumber;
	}
	public void setVisaTypeNumber(int visaTypeNumber) {
		this.visaTypeNumber = visaTypeNumber;
	}
	public int getVisaCategoryId() {
		return visaCategoryId;
	}
	public void setVisaCategoryId(int visaCategoryId) {
		this.visaCategoryId = visaCategoryId;
	}
	public String getVisaCategory() {
		return visaCategory;
	}
	public void setVisaCategory(String visaCategory) {
		this.visaCategory = visaCategory;
	}
	
	
}
