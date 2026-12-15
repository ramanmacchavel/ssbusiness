package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "UserDetails", uniqueConstraints = { @UniqueConstraint(columnNames = { "email"})})
public class UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "userId", updatable = false, nullable = false)
	private int userId;
	private String email;
	private String userPassword;
	private String userFirstName;
	private String userLastName;
	private String Designation;
	private int userRole;
	private boolean dashboard;
	private boolean employee;
	private boolean company;
	private boolean invoice;
	private boolean receiveMoney;
	private boolean spendMoney;
	private boolean purchaseDetail;
	private boolean dailyWork;
	private boolean createCompany;
	private boolean createVisa;
	private boolean fleetMgnt;
	private boolean contact;
	private boolean customerVisa;
	private boolean companyEmployee;
	private boolean ticketImventory;
	private boolean tourInvoice;
	private boolean dataEntry;
	private boolean invoiceIndia;
	private boolean dataEntryindia;
	@Column(columnDefinition = "int default 0")
	private int otp;
	private String totpSecret;
	@Column(columnDefinition = "boolean default false")
	private boolean totpEnabled;
	
	public int getOtp() {
		return otp;
	}
	public void setOtp(int otp) {
		this.otp = otp;
	}
	public String getTotpSecret() {
		return totpSecret;
	}
	public void setTotpSecret(String totpSecret) {
		this.totpSecret = totpSecret;
	}
	public boolean isTotpEnabled() {
		return totpEnabled;
	}
	public void setTotpEnabled(boolean totpEnabled) {
		this.totpEnabled = totpEnabled;
	}
	public boolean isInvoiceIndia() {
		return invoiceIndia;
	}
	public void setInvoiceIndia(boolean invoiceIndia) {
		this.invoiceIndia = invoiceIndia;
	}
	public boolean isDataEntryindia() {
		return dataEntryindia;
	}
	public void setDataEntryindia(boolean dataEntryindia) {
		this.dataEntryindia = dataEntryindia;
	}
	public boolean isDataEntry() {
		return dataEntry;
	}
	public void setDataEntry(boolean dataEntry) {
		this.dataEntry = dataEntry;
	}
	public boolean isTourInvoice() {
		return tourInvoice;
	}
	public void setTourInvoice(boolean tourInvoice) {
		this.tourInvoice = tourInvoice;
	}
	public boolean isTicketImventory() {
		return ticketImventory;
	}
	public void setTicketImventory(boolean ticketImventory) {
		this.ticketImventory = ticketImventory;
	}
	public boolean isContact() {
		return contact;
	}
	public void setContact(boolean contact) {
		this.contact = contact;
	}
	public boolean isCustomerVisa() {
		return customerVisa;
	}
	public void setCustomerVisa(boolean customerVisa) {
		this.customerVisa = customerVisa;
	}
	public boolean isCompanyEmployee() {
		return companyEmployee;
	}
	public void setCompanyEmployee(boolean companyEmployee) {
		this.companyEmployee = companyEmployee;
	}
	public boolean isFleetMgnt() {
		return fleetMgnt;
	}
	public void setFleetMgnt(boolean fleetMgnt) {
		this.fleetMgnt = fleetMgnt;
	}
	public boolean isDashboard() {
		return dashboard;
	}
	public void setDashboard(boolean dashboard) {
		this.dashboard = dashboard;
	}
	public boolean isEmployee() {
		return employee;
	}
	public void setEmployee(boolean employee) {
		this.employee = employee;
	}
	public boolean isCompany() {
		return company;
	}
	public void setCompany(boolean company) {
		this.company = company;
	}
	public boolean isInvoice() {
		return invoice;
	}
	public void setInvoice(boolean invoice) {
		this.invoice = invoice;
	}
	public boolean isReceiveMoney() {
		return receiveMoney;
	}
	public void setReceiveMoney(boolean receiveMoney) {
		this.receiveMoney = receiveMoney;
	}
	public boolean isSpendMoney() {
		return spendMoney;
	}
	public void setSpendMoney(boolean spendMoney) {
		this.spendMoney = spendMoney;
	}
	public boolean isPurchaseDetail() {
		return purchaseDetail;
	}
	public void setPurchaseDetail(boolean purchaseDetail) {
		this.purchaseDetail = purchaseDetail;
	}
	public boolean isDailyWork() {
		return dailyWork;
	}
	public void setDailyWork(boolean dailyWork) {
		this.dailyWork = dailyWork;
	}
	public boolean isCreateCompany() {
		return createCompany;
	}
	public void setCreateCompany(boolean createCompany) {
		this.createCompany = createCompany;
	}
	public boolean isCreateVisa() {
		return createVisa;
	}
	public void setCreateVisa(boolean createVisa) {
		this.createVisa = createVisa;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getUserPassword() {
		return userPassword;
	}
	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}
	public String getUserFirstName() {
		return userFirstName;
	}
	public void setUserFirstName(String userFirstName) {
		this.userFirstName = userFirstName;
	}
	public String getUserLastName() {
		return userLastName;
	}
	public void setUserLastName(String userLastName) {
		this.userLastName = userLastName;
	}
	public String getDesignation() {
		return Designation;
	}
	public void setDesignation(String designation) {
		Designation = designation;
	}
	public int getUserRole() {
		return userRole;
	}
	public void setUserRole(int userRole) {
		this.userRole = userRole;
	}
	
	
	
}
