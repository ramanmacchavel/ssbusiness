package com.ssbusiness.setup.rest.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import com.ssbusiness.setup.dto.SSUserDetailsDto;
import com.ssbusiness.setup.dto.UserDetailsDto;
import com.ssbusiness.setup.rest.service.LoginService;
import com.ssbusiness.setup.rest.service.ServiceProvider;

@RestController
public class LoginController implements LoginApi{

    @Autowired
    private ServiceProvider serviceProvider;    
    
	@Override
	public SSUserDetailsDto setUserDetails(String version, SSUserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.setUserDetails(userDetailsDto);
	}

	@Override
	public SSUserDetailsDto checkUserDetails(String version, SSUserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.checkUserDetails(userDetailsDto);
	}

	@Override
	public List<SSUserDetailsDto> getListUserDetails() throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.getListUserDetails();
	}

	@Override
	public SSUserDetailsDto getUserDetails(String version, SSUserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.getUserDetails(userDetailsDto);
	}

	@Override
	public UserDetailsDto createBackOfficeUser(String version, UserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.createBackOfficeUser(userDetailsDto);
	}

	@Override
	public UserDetailsDto checkBackOfficeUser(String version, UserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.checkBackOfficeUser(userDetailsDto);
	}
	
	@Override
	public UserDetailsDto verifyBackOfficeOtp(String version, UserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.verifyBackOfficeOtp(userDetailsDto);
	}
	
	@Override
	public UserDetailsDto enableTotp(String version, UserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.enableTotp(userDetailsDto);
	}
	
	@Override
	public UserDetailsDto verifyTotp(String version, UserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.verifyTotp(userDetailsDto);
	}

	@Override
	public List<UserDetailsDto> getBackOfficeUserList() throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.getBackOfficeUserList();
	}

	@Override
	public UserDetailsDto getBackOfficeUser(String version, UserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.getBackOfficeUser(userDetailsDto);
	}

	@Override
	public SSUserDetailsDto editUserDetails(String version, SSUserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.editUserDetails(userDetailsDto);
	}

	@Override
	public UserDetailsDto deleteBackOfficeUser(String version, UserDetailsDto userDetailsDto) throws Exception {
		LoginService loginService = serviceProvider.getLoginService("");
		return loginService.deleteBackOfficeUser(userDetailsDto);
	}

}
