package com.ssbusiness.setup.rest.service;

import java.util.List;

import com.ssbusiness.setup.dto.SSUserDetailsDto;
import com.ssbusiness.setup.dto.UserDetailsDto;

public interface LoginService {

	public SSUserDetailsDto setUserDetails(SSUserDetailsDto userDetailsDto);
	
	public SSUserDetailsDto checkUserDetails(SSUserDetailsDto userDetailsDto);
	
	public List<SSUserDetailsDto> getListUserDetails();
	
	public SSUserDetailsDto getUserDetails(SSUserDetailsDto userDetailsDto);
	
	public UserDetailsDto createBackOfficeUser(UserDetailsDto userDetailsDto);

	public UserDetailsDto checkBackOfficeUser(UserDetailsDto userDetailsDto);
	
	public UserDetailsDto verifyBackOfficeOtp(UserDetailsDto userDetailsDto);
	
	public UserDetailsDto enableTotp(UserDetailsDto userDetailsDto);
	
	public UserDetailsDto verifyTotp(UserDetailsDto userDetailsDto);

	public List<UserDetailsDto> getBackOfficeUserList();

	public UserDetailsDto getBackOfficeUser(UserDetailsDto userDetailsDto);
	
	public SSUserDetailsDto editUserDetails(SSUserDetailsDto userDetailsDto);
	
	public UserDetailsDto deleteBackOfficeUser(UserDetailsDto userDetailsDto);
}
