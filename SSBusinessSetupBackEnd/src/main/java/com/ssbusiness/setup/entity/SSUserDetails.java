package com.ssbusiness.setup.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "SSUserDetails", uniqueConstraints = { @UniqueConstraint(columnNames = { "userEmail"})})
public class SSUserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "userId", updatable = false, nullable = false)
	private int userId;
	private String userEmail;
	private String userPassword;
	private String userFirstName;
	private String userLastName;
	private String userDob;
	private int userOtp;
	private String contactNum;
	private String nationality;
	private String alternateContact;
	private boolean readyForCollection;
	private int passportFileId;
	private Date passportExpiry;
	private String passportNote;
	private int visaFileId;
	private Date visaExpiry;
	private String visaNote;
	private int idProofFileId;
	private Date idProofExpiry;
	private String idProofNote;
	
	public String getContactNum() {
		return contactNum;
	}
	public void setContactNum(String contactNum) {
		this.contactNum = contactNum;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public String getAlternateContact() {
		return alternateContact;
	}
	public void setAlternateContact(String alternateContact) {
		this.alternateContact = alternateContact;
	}
	public boolean isReadyForCollection() {
		return readyForCollection;
	}
	public void setReadyForCollection(boolean readyForCollection) {
		this.readyForCollection = readyForCollection;
	}
	public int getPassportFileId() {
		return passportFileId;
	}
	public void setPassportFileId(int passportFileId) {
		this.passportFileId = passportFileId;
	}
	public Date getPassportExpiry() {
		return passportExpiry;
	}
	public void setPassportExpiry(Date passportExpiry) {
		this.passportExpiry = passportExpiry;
	}
	public String getPassportNote() {
		return passportNote;
	}
	public void setPassportNote(String passportNote) {
		this.passportNote = passportNote;
	}
	public int getVisaFileId() {
		return visaFileId;
	}
	public void setVisaFileId(int visaFileId) {
		this.visaFileId = visaFileId;
	}
	public Date getVisaExpiry() {
		return visaExpiry;
	}
	public void setVisaExpiry(Date visaExpiry) {
		this.visaExpiry = visaExpiry;
	}
	public String getVisaNote() {
		return visaNote;
	}
	public void setVisaNote(String visaNote) {
		this.visaNote = visaNote;
	}
	public int getIdProofFileId() {
		return idProofFileId;
	}
	public void setIdProofFileId(int idProofFileId) {
		this.idProofFileId = idProofFileId;
	}
	public Date getIdProofExpiry() {
		return idProofExpiry;
	}
	public void setIdProofExpiry(Date idProofExpiry) {
		this.idProofExpiry = idProofExpiry;
	}
	public String getIdProofNote() {
		return idProofNote;
	}
	public void setIdProofNote(String idProofNote) {
		this.idProofNote = idProofNote;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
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
	public String getUserDob() {
		return userDob;
	}
	public void setUserDob(String userDob) {
		this.userDob = userDob;
	}
	public int getUserOtp() {
		return userOtp;
	}
	public void setUserOtp(int userOtp) {
		this.userOtp = userOtp;
	}
	
	
}
