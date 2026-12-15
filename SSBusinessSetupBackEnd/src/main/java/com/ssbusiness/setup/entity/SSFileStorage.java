package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSFileStorage")
public class SSFileStorage {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "fileStorageId", updatable = false, nullable = false)
	private int fileStorageId;
	private int categoryType;			// 1- Spend money, 2 - Recieve Money, 3 - Purchase, 4 - Employee
	private int categoryId;
	private int companyId;
	private String fileType;
	private String fileDescription;
	private Date fileExpiry;
	private String fileName;
	private String fileTypeName;
	private int uploadedBy;                // 1 - Customer, 2 - Back office
	
	public String getFileTypeName() {
		return fileTypeName;
	}
	public void setFileTypeName(String fileTypeName) {
		this.fileTypeName = fileTypeName;
	}
	public int getCategoryType() {
		return categoryType;
	}
	public void setCategoryType(int categoryType) {
		this.categoryType = categoryType;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public int getUploadedBy() {
		return uploadedBy;
	}
	public void setUploadedBy(int uploadedBy) {
		this.uploadedBy = uploadedBy;
	}
	public int getCompanyId() {
		return companyId;
	}
	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}
	public int getFileStorageId() {
		return fileStorageId;
	}
	public void setFileStorageId(int fileStorageId) {
		this.fileStorageId = fileStorageId;
	}
	public String getFileType() {
		return fileType;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}
	public String getFileDescription() {
		return fileDescription;
	}
	public void setFileDescription(String fileDescription) {
		this.fileDescription = fileDescription;
	}
	public Date getFileExpiry() {
		return fileExpiry;
	}
	public void setFileExpiry(Date fileExpiry) {
		this.fileExpiry = fileExpiry;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
	
}
