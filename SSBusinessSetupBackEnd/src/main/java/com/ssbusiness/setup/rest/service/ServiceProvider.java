package com.ssbusiness.setup.rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ServiceProvider {

	@Autowired
	FilesStorageService filesStorageService;
	
	@Autowired
	LoginService loginService;
	
	@Autowired
	VisaProcessService visaProcessService;
	
	@Autowired
	AccountsService accountsService;
	
	public FilesStorageService getFilesStorageService(String version) {
		return filesStorageService;
	}
	
	public LoginService getLoginService(String version) {
		return loginService;
	}
	
	public VisaProcessService getVisaProcessService(String version) {
		return visaProcessService;
	}
	
	public AccountsService getAccountsService(String version) {
		return accountsService;
	}
}
