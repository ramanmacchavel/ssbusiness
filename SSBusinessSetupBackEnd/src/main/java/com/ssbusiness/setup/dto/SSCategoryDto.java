package com.ssbusiness.setup.dto;

public class SSCategoryDto {

	private int categoryId;
	private int categoryType;		// 1 - Spend Money, 2 - Receive Money, 3 - Company List, 4 - Company Employee, 5 - Invoice
	private String categoryName;
	private int errCode;
	private String errSuccess;
	
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public int getCategoryType() {
		return categoryType;
	}
	public void setCategoryType(int categoryType) {
		this.categoryType = categoryType;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public int getErrCode() {
		return errCode;
	}
	public void setErrCode(int errCode) {
		this.errCode = errCode;
	}
	public String getErrSuccess() {
		return errSuccess;
	}
	public void setErrSuccess(String errSuccess) {
		this.errSuccess = errSuccess;
	}
	
}
