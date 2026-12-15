package com.ssbusiness.setup.dto;

import java.sql.Date;

public class ExpiringDocumentDto {

	private String companyName;
	private int companyId;
	private String fileType;
	private String fileDescription;
	private Date fileExpiry;
	private String fileName;
	private int nofDaysToExpiry;
	
	public int getNofDaysToExpiry() {
		return nofDaysToExpiry;
	}
	public void setNofDaysToExpiry(int nofDaysToExpiry) {
		this.nofDaysToExpiry = nofDaysToExpiry;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public int getCompanyId() {
		return companyId;
	}
	public void setCompanyId(int companyId) {
		this.companyId = companyId;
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
