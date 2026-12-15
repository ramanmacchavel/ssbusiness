package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSPurchaseCategory")
public class SSPurchaseCategory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "purchaseCategoryId", updatable = false, nullable = false)
	private int purchaseCategoryId;
	private String categoryName;
	
	public int getPurchaseCategoryId() {
		return purchaseCategoryId;
	}
	public void setPurchaseCategoryId(int purchaseCategoryId) {
		this.purchaseCategoryId = purchaseCategoryId;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	
	
}
