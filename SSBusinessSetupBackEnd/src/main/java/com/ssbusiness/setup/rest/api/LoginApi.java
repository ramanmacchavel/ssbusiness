package com.ssbusiness.setup.rest.api;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ssbusiness.setup.dto.SSUserDetailsDto;
import com.ssbusiness.setup.dto.UserDetailsDto;

@RequestMapping("/{version}")
public interface LoginApi {

	@PostMapping(value = "/setUserDetails", produces = { "application/json" }, consumes = { "application/json" })
	SSUserDetailsDto setUserDetails(@PathVariable("version") String version, @RequestBody SSUserDetailsDto userDetailsDto) throws Exception;

	@PostMapping(value = "/editUserDetails", produces = { "application/json" }, consumes = { "application/json" })
	SSUserDetailsDto editUserDetails(@PathVariable("version") String version, @RequestBody SSUserDetailsDto userDetailsDto) throws Exception;

	@PostMapping(value = "/checkUserDetails", produces = { "application/json" }, consumes = { "application/json" })
	SSUserDetailsDto checkUserDetails(@PathVariable("version") String version, @RequestBody SSUserDetailsDto userDetailsDto) throws Exception;
	
	@GetMapping(value = "/getListUserDetails")
	List<SSUserDetailsDto> getListUserDetails() throws Exception;

	@PostMapping(value = "/getUserDetails", produces = { "application/json" }, consumes = { "application/json" })
	SSUserDetailsDto getUserDetails(@PathVariable("version") String version, @RequestBody SSUserDetailsDto userDetailsDto) throws Exception;

	@PostMapping(value = "/createBackOfficeUser", produces = { "application/json" }, consumes = { "application/json" })
	UserDetailsDto createBackOfficeUser(@PathVariable("version") String version, @RequestBody UserDetailsDto userDetailsDto) throws Exception;

	@PostMapping(value = "/deleteBackOfficeUser", produces = { "application/json" }, consumes = { "application/json" })
	UserDetailsDto deleteBackOfficeUser(@PathVariable("version") String version, @RequestBody UserDetailsDto userDetailsDto) throws Exception;

	@PostMapping(value = "/checkBackOfficeUser", produces = { "application/json" }, consumes = { "application/json" })
	UserDetailsDto checkBackOfficeUser(@PathVariable("version") String version, @RequestBody UserDetailsDto userDetailsDto) throws Exception;
	
	@PostMapping(value = "/verifyBackOfficeOtp", produces = { "application/json" }, consumes = { "application/json" })
	UserDetailsDto verifyBackOfficeOtp(@PathVariable("version") String version, @RequestBody UserDetailsDto userDetailsDto) throws Exception;
	
	@PostMapping(value = "/enableTotp", produces = { "application/json" }, consumes = { "application/json" })
	UserDetailsDto enableTotp(@PathVariable("version") String version, @RequestBody UserDetailsDto userDetailsDto) throws Exception;
	
	@PostMapping(value = "/verifyTotp", produces = { "application/json" }, consumes = { "application/json" })
	UserDetailsDto verifyTotp(@PathVariable("version") String version, @RequestBody UserDetailsDto userDetailsDto) throws Exception;
	
	@GetMapping(value = "/getBackOfficeUserList")
	List<UserDetailsDto> getBackOfficeUserList() throws Exception;

	@PostMapping(value = "/getBackOfficeUser", produces = { "application/json" }, consumes = { "application/json" })
	UserDetailsDto getBackOfficeUser(@PathVariable("version") String version, @RequestBody UserDetailsDto userDetailsDto) throws Exception;

}
