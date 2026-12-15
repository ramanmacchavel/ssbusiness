package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SSEmployee")
public class SSEmployee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "employeeId", updatable = false, nullable = false)
	private int employeeId;
	private int companyId;
	private String employeeName;
	private String employeePosition;
	private String employeeIdNumber;
	private int employeeFileId;
	@Column(nullable = true)
	private int employeeFileId2;
	@Column(nullable = true)
	private int employeeFileId3;
	@Column(nullable = true)
	private int employeeFileId4;
	@Column(nullable = true)
	private int employeeFileId5;
	private String relatedInformation;
	@Column(nullable = true)
	private boolean passportWithUs;
	private Date passportTakenDate;
	@Column(nullable = true)
	private boolean passportReturned;
	private Date passportReturnedDate;
	@Column(columnDefinition="TEXT")
	private String remarks;
	
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public boolean isPassportWithUs() {
		return passportWithUs;
	}
	public void setPassportWithUs(boolean passportWithUs) {
		this.passportWithUs = passportWithUs;
	}
	public Date getPassportTakenDate() {
		return passportTakenDate;
	}
	public void setPassportTakenDate(Date passportTakenDate) {
		this.passportTakenDate = passportTakenDate;
	}
	public boolean isPassportReturned() {
		return passportReturned;
	}
	public void setPassportReturned(boolean passportReturned) {
		this.passportReturned = passportReturned;
	}
	public Date getPassportReturnedDate() {
		return passportReturnedDate;
	}
	public void setPassportReturnedDate(Date passportReturnedDate) {
		this.passportReturnedDate = passportReturnedDate;
	}
	public int getEmployeeFileId2() {
		return employeeFileId2;
	}
	public void setEmployeeFileId2(int employeeFileId2) {
		this.employeeFileId2 = employeeFileId2;
	}
	public int getEmployeeFileId3() {
		return employeeFileId3;
	}
	public void setEmployeeFileId3(int employeeFileId3) {
		this.employeeFileId3 = employeeFileId3;
	}
	public int getEmployeeFileId4() {
		return employeeFileId4;
	}
	public void setEmployeeFileId4(int employeeFileId4) {
		this.employeeFileId4 = employeeFileId4;
	}
	public int getEmployeeFileId5() {
		return employeeFileId5;
	}
	public void setEmployeeFileId5(int employeeFileId5) {
		this.employeeFileId5 = employeeFileId5;
	}
	public String getEmployeeIdNumber() {
		return employeeIdNumber;
	}
	public void setEmployeeIdNumber(String employeeIdNumber) {
		this.employeeIdNumber = employeeIdNumber;
	}
	public int getCompanyId() {
		return companyId;
	}
	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}
	public String getRelatedInformation() {
		return relatedInformation;
	}
	public void setRelatedInformation(String relatedInformation) {
		this.relatedInformation = relatedInformation;
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getEmployeePosition() {
		return employeePosition;
	}
	public void setEmployeePosition(String employeePosition) {
		this.employeePosition = employeePosition;
	}
	public int getEmployeeFileId() {
		return employeeFileId;
	}
	public void setEmployeeFileId(int employeeFileId) {
		this.employeeFileId = employeeFileId;
	}
	
	
}
