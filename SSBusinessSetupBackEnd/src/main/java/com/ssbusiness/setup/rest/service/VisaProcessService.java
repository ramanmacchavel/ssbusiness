package com.ssbusiness.setup.rest.service;

import java.util.List;

import org.springframework.web.bind.annotation.RequestBody;

import com.ssbusiness.setup.dto.CompanyDto;
import com.ssbusiness.setup.dto.SSCompanyListDto;
import com.ssbusiness.setup.dto.SSTourPackageDto;
import com.ssbusiness.setup.dto.SSTransactionDto;
import com.ssbusiness.setup.dto.SSVisaDto;
import com.ssbusiness.setup.entity.SSFileStorage;

public interface VisaProcessService {

	public CompanyDto createCompany(CompanyDto companyDto);
	
	public SSTransactionDto createTransaction(SSTransactionDto ssTransactionDto);
	
	public List<SSTransactionDto> listTransaction();
	
	public CompanyDto editCompany(CompanyDto companyDto);
	
	public List<CompanyDto> listCompany();
	
	public CompanyDto getCompanyDetails(CompanyDto companyDto);
	
	public SSFileStorage getFileDetail(SSFileStorage ssFileStorage);
	
	public List<SSFileStorage> getFileDetailList(List<SSFileStorage> fileIdList);
	
	public List<CompanyDto> listCompanyForUser(CompanyDto companyDto);
	
	public SSCompanyListDto createSSCompany(SSCompanyListDto SSCompanyListDto) ;
	
	public SSCompanyListDto editSSCompany(SSCompanyListDto ssCompanyListDto) ;
	
	public SSCompanyListDto getSSCompanyDetails(SSCompanyListDto ssCompanyListDto) ;
	
	public List<SSCompanyListDto> listSSCompany(SSCompanyListDto ssCompanyListDto) ;
	
	public CompanyDto deleteCompany(CompanyDto companyDto) ;
	
	public SSCompanyListDto deleteSSCompany(SSCompanyListDto ssCompanyListDto) ;

	public SSVisaDto createSSVisa(SSVisaDto ssVisaDto);
	
	public List<SSVisaDto> listSSVisa(SSVisaDto ssVisaDto);
	
	public SSVisaDto deleteSSVisa(SSVisaDto ssVisaDto);
	
	public SSVisaDto createSSVisaCategory(SSVisaDto ssVisaDto);
	
	public List<SSVisaDto> listSSVisaCategory(SSVisaDto ssVisaDto);
	
	public SSVisaDto deleteSSVisaCategory(SSVisaDto ssVisaDto);
	
	public SSTourPackageDto createTourPackage(SSTourPackageDto ssTourPackageDto);

	public SSTourPackageDto deleteTourPackage(SSTourPackageDto ssTourPackageDto);

	public SSTourPackageDto editTourPackage(SSTourPackageDto ssTourPackageDto);

	public SSTourPackageDto getTourPackageDetails(SSTourPackageDto ssTourPackageDto);
	
	public List<SSTourPackageDto> listTourPackage(SSTourPackageDto ssTourPackageDto);
}
