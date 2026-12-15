package com.ssbusiness.setup.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.ssbusiness.setup.entity.SSFileStorage;

public class SSPurchaseDto {

	private int purchaseId;
	private int categoryId;
	private Date purchaseDate;
	private String buyerCompany;
	private String buyerAccountNumber;
	private String description;
	private String payCompany;
	private String bankName;
	private Date chequePaymentDate;
	private Date debitDate;
	private String chequeCopy;
	private float payment;
	private float toatl;
	private String remark;
	private String categoryName;
	private boolean listAll;
	private List<SSFileStorage> fileList = new ArrayList<SSFileStorage>();
	private int errCode;
	private String errMessage;
	
	public List<SSFileStorage> getFileList() {
		return fileList;
	}
	public void setFileList(List<SSFileStorage> fileList) {
		this.fileList = fileList;
	}
	public String getChequeCopy() {
		return chequeCopy;
	}
	public void setChequeCopy(String chequeCopy) {
		this.chequeCopy = chequeCopy;
	}
	public String getBuyerAccountNumber() {
		return buyerAccountNumber;
	}
	public void setBuyerAccountNumber(String buyerAccountNumber) {
		this.buyerAccountNumber = buyerAccountNumber;
	}
	public boolean isListAll() {
		return listAll;
	}
	public void setListAll(boolean listAll) {
		this.listAll = listAll;
	}
	public int getPurchaseId() {
		return purchaseId;
	}
	public void setPurchaseId(int purchaseId) {
		this.purchaseId = purchaseId;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public Date getPurchaseDate() {
		return purchaseDate;
	}
	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}
	public String getBuyerCompany() {
		return buyerCompany;
	}
	public void setBuyerCompany(String buyerCompany) {
		this.buyerCompany = buyerCompany;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getPayCompany() {
		return payCompany;
	}
	public void setPayCompany(String payCompany) {
		this.payCompany = payCompany;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public Date getChequePaymentDate() {
		return chequePaymentDate;
	}
	public void setChequePaymentDate(Date chequePaymentDate) {
		this.chequePaymentDate = chequePaymentDate;
	}
	public Date getDebitDate() {
		return debitDate;
	}
	public void setDebitDate(Date debitDate) {
		this.debitDate = debitDate;
	}
	public float getPayment() {
		return payment;
	}
	public void setPayment(float payment) {
		this.payment = payment;
	}
	public float getToatl() {
		return toatl;
	}
	public void setToatl(float toatl) {
		this.toatl = toatl;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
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
	public String getErrMessage() {
		return errMessage;
	}
	public void setErrMessage(String errMessage) {
		this.errMessage = errMessage;
	}
	
	
}
