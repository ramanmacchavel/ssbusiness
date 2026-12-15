package com.ssbusiness.setup.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;

import com.ssbusiness.setup.entity.SSItemDetail;

public class SSInvoiceDto {

	private int invoiceId;
	private int categoryId;
	private int srNumber;
	private int userId;
	private String invoiceName;
	private String customerContact;
	private Date invoiceDate;
	private Date dueDate;
	private String invoiceNumber;
	private String reference;
	private int status;					// 1 - Tickets Sent, 2 - Invoice Generated, 3 - Amount Received, 4 - Pending
	private int branding;				// 1 - Standard, 2 - Special Projects, 3 - Very Orange Invoice
	private int amountsAre;				// 1 - Tax Exclusive, 2 - Tax Inclusive, 3 - No Tax
	private List<SSItemDetail> itemList = new ArrayList<SSItemDetail>();
	private float totalAmount;
	private boolean getAll;
	private String refFile;	
	private String refFile2;
	private String refFile3;
	private String refFile4;
	private String refFile5;
	private String personName;
	private String workName;
	private int errCode;
	private String errMessage;
	
	public String getRefFile2() {
		return refFile2;
	}
	public void setRefFile2(String refFile2) {
		this.refFile2 = refFile2;
	}
	public String getRefFile3() {
		return refFile3;
	}
	public void setRefFile3(String refFile3) {
		this.refFile3 = refFile3;
	}
	public String getRefFile4() {
		return refFile4;
	}
	public void setRefFile4(String refFile4) {
		this.refFile4 = refFile4;
	}
	public String getRefFile5() {
		return refFile5;
	}
	public void setRefFile5(String refFile5) {
		this.refFile5 = refFile5;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getRefFile() {
		return refFile;
	}
	public void setRefFile(String refFile) {
		this.refFile = refFile;
	}
	public String getPersonName() {
		return personName;
	}
	public void setPersonName(String personName) {
		this.personName = personName;
	}
	public String getWorkName() {
		return workName;
	}
	public void setWorkName(String workName) {
		this.workName = workName;
	}
	public String getCustomerContact() {
		return customerContact;
	}
	public void setCustomerContact(String customerContact) {
		this.customerContact = customerContact;
	}
	public boolean isGetAll() {
		return getAll;
	}
	public void setGetAll(boolean getAll) {
		this.getAll = getAll;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public int getSrNumber() {
		return srNumber;
	}
	public void setSrNumber(int srNumber) {
		this.srNumber = srNumber;
	}
	public float getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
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
	public List<SSItemDetail> getItemList() {
		return itemList;
	}
	public void setItemList(List<SSItemDetail> itemList) {
		this.itemList = itemList;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}
	public String getInvoiceName() {
		return invoiceName;
	}
	public void setInvoiceName(String invoiceName) {
		this.invoiceName = invoiceName;
	}
	public Date getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public Date getDueDate() {
		return dueDate;
	}
	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}
	public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	public String getReference() {
		return reference;
	}
	public void setReference(String reference) {
		this.reference = reference;
	}
	public int getBranding() {
		return branding;
	}
	public void setBranding(int branding) {
		this.branding = branding;
	}
	public int getAmountsAre() {
		return amountsAre;
	}
	public void setAmountsAre(int amountsAre) {
		this.amountsAre = amountsAre;
	}

	
}
