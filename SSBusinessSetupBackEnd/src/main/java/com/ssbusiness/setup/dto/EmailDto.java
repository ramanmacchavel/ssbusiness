package com.ssbusiness.setup.dto;

import java.util.List;

public class EmailDto {

	private String emailFrom;
	private List<String> emailTo;
	private List<String> emailCc;
	private List<String> emailBcc;
	private String subject;
	private String body;
	private String userName;
	private String password;
	private String host;
	private String port;
	private int errorCode;
	private String errorMessage;
	
	public String getHost() {
		return host;
	}
	public void setHost(String host) {
		this.host = host;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public String getEmailFrom() {
		return emailFrom;
	}
	public void setEmailFrom(String emailFrom) {
		this.emailFrom = emailFrom;
	}
	public List<String> getEmailTo() {
		return emailTo;
	}
	public void setEmailTo(List<String> emailTo) {
		this.emailTo = emailTo;
	}
	public List<String> getEmailCc() {
		return emailCc;
	}
	public void setEmailCc(List<String> emailCc) {
		this.emailCc = emailCc;
	}
	public List<String> getEmailBcc() {
		return emailBcc;
	}
	public void setEmailBcc(List<String> emailBcc) {
		this.emailBcc = emailBcc;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	
	
}
