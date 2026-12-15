package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSInvoice")
public class SSInvoice {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "invoiceId", updatable = false, nullable = false)
	private int invoiceId;
	private int categoryId;
	private int userId;
	private String invoiceName;
	private String customerContact;
	private Date invoiceDate;
	private Date dueDate;
	private String invoiceNumber;
	private String reference;
	private int status;					// 1 - Tickets Sent, 2 - Invoice Generated, 3 - Amount Received
	private int branding;				// 1 - Standard, 2 - Special Projects, 3 - Very Orange Invoice
	private int amountsAre;				// 1 - Tax Exclusive, 2 - Tax Inclusive, 3 - No Tax
	private float totalAmount;
	private String refFile;
	private String refFile2;
	private String refFile3;
	private String refFile4;
	private String refFile5;
	private String personName;
	private String workName;
	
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
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public float getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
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
