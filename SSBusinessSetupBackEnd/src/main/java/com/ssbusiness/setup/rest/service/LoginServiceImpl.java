package com.ssbusiness.setup.rest.service;

import java.security.SecureRandom;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import com.ssbusiness.setup.common.EntityDtoMapper;
import com.ssbusiness.setup.common.TotpUtil;
import com.ssbusiness.setup.dto.SSUserDetailsDto;
import com.ssbusiness.setup.dto.UserDetailsDto;
import com.ssbusiness.setup.entity.SSUserDetails;
import com.ssbusiness.setup.entity.UserDetails;
import com.ssbusiness.setup.repo.SSUserDetailsRepo;
import com.ssbusiness.setup.repo.UserDetailsRepo;

@Service
public class LoginServiceImpl implements LoginService{

	private static final Logger log = LoggerFactory.getLogger(LoginServiceImpl.class);
	@Autowired
	SSUserDetailsRepo ssUserDetailsRepo;
	
	@Autowired
	UserDetailsRepo userDetailsRepo;
	
	@Autowired
	EntityDtoMapper entityDtoMapper;
	
	@Autowired
	JavaMailSender javaMailSender;
	
	private static ExecutorService exService = Executors.newCachedThreadPool();
	private static final String TOTP_ISSUER = "SSBusinessSetup";
	
	@Override
	public SSUserDetailsDto setUserDetails(SSUserDetailsDto userDetailsDto) {
		userDetailsDto.setUserEmail(userDetailsDto.getUserEmail().toLowerCase());
		SSUserDetails ssUserDetails = null;
		try {
			ssUserDetails = ssUserDetailsRepo.save(entityDtoMapper.convertToEntity(userDetailsDto));
			userDetailsDto = entityDtoMapper.convertToDto(ssUserDetails);
			userDetailsDto.setErrCode(200);
		} catch (DataIntegrityViolationException e) {
			userDetailsDto.setErrCode(202);
			userDetailsDto.setErrMessage("This E-Mail id is already registered with us, Kindly login with this E-Mail");
			System.out.println("Exception ouccered");
//			e.printStackTrace();
		}catch (ParseException e) {
			userDetailsDto.setErrCode(201);
			userDetailsDto.setErrMessage("Something went wrong...");
			e.printStackTrace();
		}
		return userDetailsDto;
	}

	@Override
	public SSUserDetailsDto editUserDetails(SSUserDetailsDto userDetailsDto) {
		SSUserDetails ssUserDetails = ssUserDetailsRepo.findByUserEmail(userDetailsDto.getUserEmail());
		
		if(ssUserDetails == null) {
			userDetailsDto.setErrCode(121);
			userDetailsDto.setErrMessage("User Name or Password Incorrect");
		}else {
			String userPassword = ssUserDetails.getUserPassword();
			try {
				ssUserDetails = entityDtoMapper.convertToEntity(userDetailsDto);
				ssUserDetails.setUserPassword(userPassword);
				ssUserDetailsRepo.save(ssUserDetails);
				userDetailsDto.setErrCode(200);
				userDetailsDto.setErrMessage("Success");
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return null;
	}

	@Override
	public SSUserDetailsDto checkUserDetails(SSUserDetailsDto userDetailsDto) {
		SSUserDetails ssUserDetails = ssUserDetailsRepo.findByUserEmail(userDetailsDto.getUserEmail());
		SSUserDetailsDto ssUserDetailsDto = new SSUserDetailsDto();
		
		if(ssUserDetails == null) {
			ssUserDetailsDto.setErrCode(121);
			ssUserDetailsDto.setErrMessage("User Name or Password Incorrect");
		}else {
			if(ssUserDetails.getUserPassword().equals(userDetailsDto.getUserPassword())) {
				ssUserDetailsDto = entityDtoMapper.convertToDto(ssUserDetails);
				ssUserDetailsDto.setUserPassword("");
				ssUserDetailsDto.setErrCode(200);
				ssUserDetailsDto.setErrMessage("Valid User");	
			}else {
				ssUserDetailsDto.setErrCode(121);
				ssUserDetailsDto.setErrMessage("User Name or Password Incorrect");
			}
		}
		return ssUserDetailsDto;
	}

	@Override
	public List<SSUserDetailsDto> getListUserDetails() {
		List<SSUserDetailsDto> userList =  new ArrayList<SSUserDetailsDto>();
		
		for(SSUserDetails ssUserDetails : ssUserDetailsRepo.findAll()) {
			ssUserDetails.setUserPassword("");
			userList.add(entityDtoMapper.convertToDto(ssUserDetails));
		}
		
		return userList;
	}

	@Override
	public SSUserDetailsDto getUserDetails(SSUserDetailsDto userDetailsDto) {
		userDetailsDto.setUserEmail(userDetailsDto.getUserEmail().toLowerCase());
		System.out.println(userDetailsDto.getUserEmail());
		SSUserDetails ssUserDetails = ssUserDetailsRepo.findByUserEmail(userDetailsDto.getUserEmail());
		SSUserDetailsDto userDto = new SSUserDetailsDto();
		
		if(ssUserDetails == null) {
			System.out.println("No record found");
		}else {
			ssUserDetails.setUserPassword("");
			userDto = entityDtoMapper.convertToDto(ssUserDetails);
		}
		
		return userDto;
	}

	@Override
	public UserDetailsDto createBackOfficeUser(UserDetailsDto userDetailsDto) {
		userDetailsDto.setEmail(userDetailsDto.getEmail().toLowerCase());
		UserDetails userDetails = null;
		try {
			userDetails = userDetailsRepo.save(entityDtoMapper.convertToEntity(userDetailsDto));
			userDetailsDto = entityDtoMapper.convertToDto(userDetails);
			userDetailsDto.setErrCode(200);
		} catch (DataIntegrityViolationException e) {
			userDetailsDto.setErrCode(202);
			userDetailsDto.setErrMessage("This E-Mail id is already registered with us, Kindly login with this E-Mail");
			System.out.println("Exception ouccered");
//			e.printStackTrace();
		}catch (ParseException e) {
			userDetailsDto.setErrCode(201);
			userDetailsDto.setErrMessage("Something went wrong...");
			e.printStackTrace();
		}
		return userDetailsDto;
	}

	@Override
	public UserDetailsDto checkBackOfficeUser(UserDetailsDto userDetailsDto) {
		UserDetails ssUserDetails = userDetailsRepo.findByEmail(userDetailsDto.getEmail().toLowerCase());
		UserDetailsDto ssUserDetailsDto = new UserDetailsDto();
		System.out.println("######################################### 1");
		if(ssUserDetails == null) {
			ssUserDetailsDto.setErrCode(121);
			ssUserDetailsDto.setErrMessage("User Name or Password Incorrect");
		}else {
			if(ssUserDetails.getUserPassword().equals(userDetailsDto.getUserPassword())) {
				int otp = generateOtp();
				ssUserDetails.setOtp(otp);
				userDetailsRepo.save(ssUserDetails);
				
//				exService.submit(new Runnable() {
//		            @Override
//		            public void run() {
//		            	sendSimpleMessage(ssUserDetails.getEmail(), otp);
//		            }
//				});	
				ssUserDetailsDto = entityDtoMapper.convertToDto(ssUserDetails);
				ssUserDetailsDto.setErrCode(200);
				ssUserDetailsDto.setErrMessage("Valid User");
				ssUserDetailsDto.setOtp(0);
				ssUserDetailsDto.setUserPassword("");
			}else {
				ssUserDetailsDto.setErrCode(121);
				ssUserDetailsDto.setErrMessage("User Name or Password Incorrect");
			}
		}
		return ssUserDetailsDto;
	}
	
	public void sendSimpleMessage(String email, int otp) {
		String[] eMailIds = new String[] { email };
		System.out.println("######################################### 2");
		try {
			MimeMessage message = javaMailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true);
			helper.setTo(eMailIds);
			helper.setSubject("You have recieved an OTP from SS Business Setup");
			
			String htmlBody = """
					<!doctype html>
					<html>
					<head>
					  <meta charset="UTF-8">
					  <style>
					    body { font-family: Arial, sans-serif; background:#f5f7fa; padding:16px; }
					    .card { max-width:420px; margin:auto; background:#ffffff; border-radius:8px; padding:20px; box-shadow:0 2px 6px rgba(0,0,0,0.08); }
					    .title { font-size:18px; font-weight:600; color:#222; margin:0 0 12px; }
					    .otp { font-size:28px; font-weight:700; letter-spacing:4px; color:#ff6b00; margin:16px 0; }
					    .note { font-size:13px; color:#444; line-height:1.5; }
					  </style>
					</head>
					<body>
					  <div class="card">
					    <div class="title">Your OTP for SS Business Setup</div>
					    <div class="otp">%s</div>
					    <div class="note">Enter this code to complete your login. It expires soon. If you did not request this, you can ignore this email.</div>
					  </div>
					</body>
					</html>
					""".formatted(otp);
			
			helper.setText(htmlBody, true);
			javaMailSender.send(message);
			System.out.println("*********************** Mail 2 *******************");
			log.info("OTP mail sent to {}", email);
		} catch (MessagingException e) {
			System.out.println("*********************** Mail 3 *******************");
			log.error("Failed to send OTP mail to {}", email, e);
		} catch (Exception e) {
			// Catch other mail/runtime exceptions to surface failures
			System.out.println("*********************** Mail 3 *******************");
			log.error("Unexpected failure while sending OTP mail to {}", email, e);
		}
	}
	@Override
	public UserDetailsDto verifyBackOfficeOtp(UserDetailsDto userDetailsDto) {
		UserDetailsDto responseDto = new UserDetailsDto();
		UserDetails user = userDetailsRepo.findByEmail(userDetailsDto.getEmail().toLowerCase());
		
		if(user == null) {
			responseDto.setErrCode(121);
			responseDto.setErrMessage("User not found");
		}else if(user.getOtp() == userDetailsDto.getOtp()) {
			user.setOtp(0); // clear otp after successful verification
			userDetailsRepo.save(user);
			
			responseDto = entityDtoMapper.convertToDto(user);
			responseDto.setErrCode(200);
			responseDto.setErrMessage("OTP Verified");
		}else {
			responseDto.setErrCode(122);
			responseDto.setErrMessage("Invalid OTP");
		}
		
		return responseDto;
	}

	@Override
	public UserDetailsDto enableTotp(UserDetailsDto userDetailsDto) {
		UserDetailsDto responseDto = new UserDetailsDto();
		UserDetails user = userDetailsRepo.findByEmail(userDetailsDto.getEmail().toLowerCase());
		
		if(user == null) {
			responseDto.setErrCode(121);
			responseDto.setErrMessage("User not found");
			return responseDto;
		}
		
		String secret = user.getTotpSecret();
		if(secret == null || secret.isEmpty()) {
			secret = TotpUtil.generateSecret();
			user.setTotpSecret(secret);
		}
		user.setTotpEnabled(true);
		userDetailsRepo.save(user);
		
		responseDto = entityDtoMapper.convertToDto(user);
		responseDto.setTotpSecret(secret);
		responseDto.setTotpAuthUrl(TotpUtil.buildOtpAuthUrl(TOTP_ISSUER, user.getEmail(), secret));
		responseDto.setErrCode(200);
		responseDto.setErrMessage("TOTP enabled");
		return responseDto;
	}
	
	@Override
	public UserDetailsDto verifyTotp(UserDetailsDto userDetailsDto) {
		UserDetailsDto responseDto = new UserDetailsDto();
		UserDetails user = userDetailsRepo.findByEmail(userDetailsDto.getEmail().toLowerCase());
		
		if(user == null) {
			responseDto.setErrCode(121);
			responseDto.setErrMessage("User not found");
		}else if(!user.isTotpEnabled() || user.getTotpSecret() == null || user.getTotpSecret().isEmpty()) {
			responseDto.setErrCode(123);
			responseDto.setErrMessage("TOTP not enabled");
		}else if(TotpUtil.verifyCode(user.getTotpSecret(), userDetailsDto.getOtp())) {
			responseDto = entityDtoMapper.convertToDto(user);
			responseDto.setTotpSecret(null); // do not expose secret on verify
			responseDto.setErrCode(200);
			responseDto.setErrMessage("TOTP Verified");
		}else {
			responseDto.setErrCode(122);
			responseDto.setErrMessage("Invalid TOTP");
		}
		
		return responseDto;
	}

	private int generateOtp() {
		// 6-digit OTP
		return 100000 + new SecureRandom().nextInt(900000);
	}

	@Override
	public List<UserDetailsDto> getBackOfficeUserList() {
		List<UserDetailsDto> userList =  new ArrayList<UserDetailsDto>();
		
		for(UserDetails ssUserDetails : userDetailsRepo.findAll()) {
			ssUserDetails.setUserPassword("");
			userList.add(entityDtoMapper.convertToDto(ssUserDetails));
		}
		
		return userList;
	}

	@Override
	public UserDetailsDto getBackOfficeUser(UserDetailsDto userDetailsDto) {
		userDetailsDto.setEmail(userDetailsDto.getEmail().toLowerCase());
		System.out.println(userDetailsDto.getEmail());
		UserDetails ssUserDetails = userDetailsRepo.findByEmail(userDetailsDto.getEmail());
		UserDetailsDto userDto = new UserDetailsDto();
		
		if(ssUserDetails == null) {
			System.out.println("No record found");
		}else {
//			ssUserDetails.setUserPassword("");
			userDto = entityDtoMapper.convertToDto(ssUserDetails);
		}
		
		return userDto;
	}

	@Override
	public UserDetailsDto deleteBackOfficeUser(UserDetailsDto userDetailsDto) {
		try {
			userDetailsRepo.deleteById(userDetailsDto.getUserId());
			userDetailsDto.setErrCode(200);
			userDetailsDto.setErrMessage("Success");
		} catch (Exception e) {
			userDetailsDto.setErrCode(283);
			userDetailsDto.setErrMessage("Failure");
		}
		return userDetailsDto;
	}

}
