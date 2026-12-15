package com.ssbusiness.setup.rest.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.ssbusiness.setup.dto.CompanyDto;
import com.ssbusiness.setup.dto.SSCompanyListDto;
import com.ssbusiness.setup.dto.SSTourPackageDto;
import com.ssbusiness.setup.dto.SSTransactionDto;
import com.ssbusiness.setup.dto.SSVisaDto;
import com.ssbusiness.setup.entity.SSFileStorage;

@RequestMapping("/visa")
public interface VisaProcessApi {

	@PostMapping(value = "/fileupload")
	SSFileStorage uploadFileToGallery(@RequestParam("file") MultipartFile file);
	
	@PostMapping(value = "/createCompany")
	CompanyDto createCompany(@RequestBody CompanyDto companyDto);

	@PostMapping(value = "/editCompany")
	CompanyDto editCompany(@RequestBody CompanyDto companyDto);

	@PostMapping(value = "/getCompanyDetails")
	CompanyDto getCompanyDetails(@RequestBody CompanyDto companyDto);

	@GetMapping(value = "/listCompany")
	List<CompanyDto> listCompany();

	@PostMapping(value = "/listCompanyForUser")
	List<CompanyDto> listCompanyForUser(@RequestBody CompanyDto companyDto);

	@PostMapping(value = "/getFileDetail")
	SSFileStorage getFileDetail(@RequestBody SSFileStorage ssFileStorage);

	@PostMapping(value = "/getFileDetailList")
	List<SSFileStorage> getFileDetailList(@RequestBody List<SSFileStorage> fileIdList);
	
	@PostMapping(value = "/deleteFile")
	java.util.Map<String, Object> deleteFile(@RequestBody SSFileStorage ssFileStorage);

	@PostMapping(value = "/createTransaction")
	SSTransactionDto createTransaction(@RequestBody SSTransactionDto ssTransactionDto);
	
	@GetMapping(value = "/listTransaction")
	List<SSTransactionDto> listTransaction();
	
	@PostMapping(value = "/createSSCompany")
	SSCompanyListDto createSSCompany(@RequestBody SSCompanyListDto SSCompanyListDto);

	@PostMapping(value = "/editSSCompany")
	SSCompanyListDto editSSCompany(@RequestBody SSCompanyListDto ssCompanyListDto);

	@PostMapping(value = "/getSSCompanyDetails")
	SSCompanyListDto getSSCompanyDetails(@RequestBody SSCompanyListDto ssCompanyListDto);

	@PostMapping(value = "/listSSCompany")
	List<SSCompanyListDto> listSSCompany(@RequestBody SSCompanyListDto ssCompanyListDto);
	
	@PostMapping(value = "/deleteCompany")
	CompanyDto deleteCompany(@RequestBody CompanyDto companyDto);

	@PostMapping(value = "/deleteSSCompany")
	SSCompanyListDto deleteSSCompany(@RequestBody SSCompanyListDto ssCompanyListDto);

	@PostMapping(value = "/createSSVisa")
	SSVisaDto createSSVisa(@RequestBody SSVisaDto ssVisaDto);

	@PostMapping(value = "/listSSVisa")
	List<SSVisaDto> listSSVisa(@RequestBody SSVisaDto ssVisaDto);
	
	@PostMapping(value = "/deleteSSVisa")
	SSVisaDto deleteSSVisa(@RequestBody SSVisaDto ssVisaDto);

	@PostMapping(value = "/createSSVisaCategory")
	SSVisaDto createSSVisaCategory(@RequestBody SSVisaDto ssVisaDto);

	@PostMapping(value = "/listSSVisaCategory")
	List<SSVisaDto> listSSVisaCategory(@RequestBody SSVisaDto ssVisaDto);
	
	@PostMapping(value = "/deleteSSVisaCategory")
	SSVisaDto deleteSSVisaCategory(@RequestBody SSVisaDto ssVisaDto);
	
	@PostMapping(value = "/createTourPackage")
	SSTourPackageDto createTourPackage(@RequestBody SSTourPackageDto ssTourPackageDto);
	
	@PostMapping(value = "/deleteTourPackage")
	SSTourPackageDto deleteTourPackage(@RequestBody SSTourPackageDto ssTourPackageDto);
	
	@PostMapping(value = "/editTourPackage")
	SSTourPackageDto editTourPackage(@RequestBody SSTourPackageDto ssTourPackageDto);
	
	@PostMapping(value = "/getTourPackageDetails")
	SSTourPackageDto getTourPackageDetails(@RequestBody SSTourPackageDto ssTourPackageDto);

	@PostMapping(value = "/listTourPackage")
	List<SSTourPackageDto> listTourPackage(@RequestBody SSTourPackageDto ssTourPackageDto);

}
