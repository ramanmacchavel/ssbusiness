package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "CompanyName", uniqueConstraints = { @UniqueConstraint(columnNames = { "name"}) })
public class CompanyName {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "companyNameId", updatable = false, nullable = false)
	private int companyNameId;
	private String name;
	
	public int getCompanyNameId() {
		return companyNameId;
	}
	public void setCompanyNameId(int companyNameId) {
		this.companyNameId = companyNameId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
}
