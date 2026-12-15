package com.ssbusiness.setup.rest.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ssbusiness.setup.dto.CompanyDto;
import com.ssbusiness.setup.dto.SSCompanyListDto;
import com.ssbusiness.setup.dto.SSTourPackageDto;
import com.ssbusiness.setup.dto.SSTransactionDto;
import com.ssbusiness.setup.dto.SSVisaDto;
import com.ssbusiness.setup.entity.SSFileStorage;
import com.ssbusiness.setup.rest.service.FilesStorageService;
import com.ssbusiness.setup.rest.service.ServiceProvider;
import com.ssbusiness.setup.rest.service.VisaProcessService;

@RestController
public class VisaProcessController implements VisaProcessApi{

    @Autowired
    private ServiceProvider serviceProvider;    
    
	@Override
	public SSFileStorage uploadFileToGallery(MultipartFile file) {
		FilesStorageService filesStorageService = serviceProvider.getFilesStorageService("");
		return filesStorageService.save(file);
	}

	@Override
	public CompanyDto createCompany(CompanyDto companyDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.createCompany(companyDto);
	}

	@Override
	public SSTransactionDto createTransaction(SSTransactionDto ssTransactionDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.createTransaction(ssTransactionDto);
	}

	@Override
	public List<SSTransactionDto> listTransaction() {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.listTransaction();
	}

	@Override
	public CompanyDto editCompany(CompanyDto companyDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.editCompany(companyDto);
	}

	@Override
	public List<CompanyDto> listCompany() {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.listCompany();
	}

	@Override
	public CompanyDto getCompanyDetails(CompanyDto companyDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.getCompanyDetails(companyDto);
	}

	@Override
	public SSFileStorage getFileDetail(SSFileStorage ssFileStorage) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.getFileDetail(ssFileStorage);
	}

	@Override
	public List<SSFileStorage> getFileDetailList(List<SSFileStorage> fileIdList) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.getFileDetailList(fileIdList);
	}
	
	@Override
	public java.util.Map<String, Object> deleteFile(SSFileStorage ssFileStorage) {
		FilesStorageService filesStorageService = serviceProvider.getFilesStorageService("");
		boolean deleted = filesStorageService.deleteById(ssFileStorage.getFileStorageId());
		java.util.Map<String, Object> resp = new java.util.HashMap<>();
		if (deleted) {
			resp.put("errCode", 200);
			resp.put("errMessage", "Success");
		} else {
			resp.put("errCode", 404);
			resp.put("errMessage", "File not found or delete failed");
		}
		return resp;
	}

	@Override
	public List<CompanyDto> listCompanyForUser(CompanyDto companyDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.listCompanyForUser(companyDto);
	}

	@Override
	public SSCompanyListDto createSSCompany(SSCompanyListDto SSCompanyListDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.createSSCompany(SSCompanyListDto);
	}

	@Override
	public SSCompanyListDto editSSCompany(SSCompanyListDto ssCompanyListDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.editSSCompany(ssCompanyListDto);
	}

	@Override
	public SSCompanyListDto getSSCompanyDetails(SSCompanyListDto ssCompanyListDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.getSSCompanyDetails(ssCompanyListDto);
	}

	@Override
	public List<SSCompanyListDto> listSSCompany(SSCompanyListDto ssCompanyListDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.listSSCompany(ssCompanyListDto);
	}

	@Override
	public CompanyDto deleteCompany(CompanyDto companyDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.deleteCompany(companyDto);
	}

	@Override
	public SSCompanyListDto deleteSSCompany(SSCompanyListDto ssCompanyListDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.deleteSSCompany(ssCompanyListDto);
	}

	@Override
	public SSVisaDto createSSVisa(SSVisaDto ssVisaDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.createSSVisa(ssVisaDto);
	}

	@Override
	public List<SSVisaDto> listSSVisa(SSVisaDto ssVisaDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.listSSVisa(ssVisaDto);
	}

	@Override
	public SSVisaDto deleteSSVisa(SSVisaDto ssVisaDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.deleteSSVisa(ssVisaDto);
	}

	@Override
	public SSVisaDto createSSVisaCategory(SSVisaDto ssVisaDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.createSSVisaCategory(ssVisaDto);
	}

	@Override
	public List<SSVisaDto> listSSVisaCategory(SSVisaDto ssVisaDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.listSSVisaCategory(ssVisaDto);
	}

	@Override
	public SSVisaDto deleteSSVisaCategory(SSVisaDto ssVisaDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.deleteSSVisaCategory(ssVisaDto);
	}

	@Override
	public SSTourPackageDto createTourPackage(SSTourPackageDto ssTourPackageDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.createTourPackage(ssTourPackageDto);
	}

	@Override
	public SSTourPackageDto deleteTourPackage(SSTourPackageDto ssTourPackageDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.deleteTourPackage(ssTourPackageDto);
	}

	@Override
	public SSTourPackageDto editTourPackage(SSTourPackageDto ssTourPackageDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.editTourPackage(ssTourPackageDto);
	}

	@Override
	public SSTourPackageDto getTourPackageDetails(SSTourPackageDto ssTourPackageDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.getTourPackageDetails(ssTourPackageDto);
	}

	@Override
	public List<SSTourPackageDto> listTourPackage(SSTourPackageDto ssTourPackageDto) {
		VisaProcessService visaProcessService = serviceProvider.getVisaProcessService("");
		return visaProcessService.listTourPackage(ssTourPackageDto);
	}

}
