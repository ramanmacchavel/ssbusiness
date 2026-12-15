package com.ssbusiness.setup.rest.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ssbusiness.setup.common.EntityDtoMapper;
import com.ssbusiness.setup.dto.CompanyDto;
import com.ssbusiness.setup.dto.SSCompanyListDto;
import com.ssbusiness.setup.dto.SSTourItenaryDto;
import com.ssbusiness.setup.dto.SSTourPackageDto;
import com.ssbusiness.setup.dto.SSTransactionDto;
import com.ssbusiness.setup.dto.SSVisaDto;
import com.ssbusiness.setup.entity.Company;
import com.ssbusiness.setup.entity.SSCompanyList;
import com.ssbusiness.setup.entity.SSEmployee;
import com.ssbusiness.setup.entity.SSFileStorage;
import com.ssbusiness.setup.entity.SSPartners;
import com.ssbusiness.setup.entity.SSTourAttraction;
import com.ssbusiness.setup.entity.SSTourItenary;
import com.ssbusiness.setup.entity.SSTourPackage;
import com.ssbusiness.setup.entity.SSTransaction;
import com.ssbusiness.setup.entity.SSVisa;
import com.ssbusiness.setup.entity.SSVisaCategory;
import com.ssbusiness.setup.repo.CompanyRepo;
import com.ssbusiness.setup.repo.FileStorageRepo;
import com.ssbusiness.setup.repo.SSEmployeeRepo;
import com.ssbusiness.setup.repo.SSPartnersRepo;
import com.ssbusiness.setup.repo.SSTourAttractionRepo;
import com.ssbusiness.setup.repo.SSTourItenaryRepo;
import com.ssbusiness.setup.repo.SSTourPackageRepo;
import com.ssbusiness.setup.repo.SSTransactionRepo;
import com.ssbusiness.setup.repo.SSVisaCategoryRepo;
import com.ssbusiness.setup.repo.SSCompanyListRepo;
import com.ssbusiness.setup.repo.SSVisaRepo;

@Service
public class VisaProcessServiceImpl implements VisaProcessService{

	@Autowired
	CompanyRepo companyRepo;
	
	@Autowired
	EntityDtoMapper entityDtoMapper;
	
	@Autowired
	SSCompanyListRepo SSCompanyListRepo;

	@Autowired
	SSVisaCategoryRepo ssVisaCategoryRepo;
	
	@Autowired
	SSVisaRepo ssVisaRepo;

    @Autowired
    FileStorageRepo fileStorageRepo;
    
    @Autowired
    SSTransactionRepo ssTransactionRepo;
    
    @Autowired
    SSPartnersRepo ssPartnersRepo;
    
    @Autowired
    SSEmployeeRepo ssEmployeeRepo;
    
    @Autowired
    SSTourPackageRepo ssTourPackageRepo;
    
    @Autowired
    SSTourAttractionRepo ssTourAttractionRepo;
    
    @Autowired
    SSTourItenaryRepo ssTourItenaryRepo;
    
	@Override
	public CompanyDto createCompany(CompanyDto companyDto) {
		try {
			Company company = companyRepo.save(entityDtoMapper.convertToEntity(companyDto));
			for(SSFileStorage file : fileStorageRepo.findByCompanyId(company.getCompanyId())) {
				fileStorageRepo.deleteById(file.getFileStorageId());
			}			
			for(SSFileStorage file : companyDto.getFilesList()) {
				file.setCompanyId(company.getCompanyId());
				fileStorageRepo.save(file);
			}
			for(SSPartners partner : companyDto.getPartnerList()) {
				partner.setCompanyId(company.getCompanyId());
				ssPartnersRepo.save(partner);
			}
			for(SSEmployee employee : companyDto.getEmployeeList()) {
				employee.setCompanyId(company.getCompanyId());
				ssEmployeeRepo.save(employee);
				
			}
			companyDto.setErrCode(200);
			companyDto.setErrString("Created Successfully");
		} catch (ParseException e) {
			companyDto.setErrCode(251);
			companyDto.setErrString("Something went wrong");
			e.printStackTrace();
		}
		return companyDto;
	}

	@Override
	public SSTransactionDto createTransaction(SSTransactionDto ssTransactionDto) {
		SSTransaction lastTransaction = ssTransactionRepo.findTop1ByOrderByTransationIdDesc();
		
		if(lastTransaction == null) {
			try {
				ssTransactionRepo.save(entityDtoMapper.convertToEntity(ssTransactionDto));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}else {
			long lastBalance = lastTransaction.getBalance();
			try {
				lastTransaction = entityDtoMapper.convertToEntity(ssTransactionDto);
				if(ssTransactionDto.getCredit() > 0) {
					lastTransaction.setBalance(ssTransactionDto.getCredit() + lastBalance );
				}else if (ssTransactionDto.getDebit() > 0) {
					if((lastBalance - ssTransactionDto.getDebit()) < 0 ) {
						ssTransactionDto.setErrCode(178);
						ssTransactionDto.setErrMessage("Insufficent Balance");
					}
					lastTransaction.setBalance(lastBalance - ssTransactionDto.getDebit());
				}
				ssTransactionRepo.save(lastTransaction);
			} catch (ParseException e) {
				e.printStackTrace();
			}
			
		}
		return ssTransactionDto;
	}

	@Override
	public List<SSTransactionDto> listTransaction() {
		List<SSTransactionDto> transList = new ArrayList<SSTransactionDto>();
		
		for(SSTransaction ssTransaction: ssTransactionRepo.findAllByOrderByTransationIdDesc()) {
			transList.add(entityDtoMapper.convertToDto(ssTransaction));
		}
		return transList;
	}

	@Override
	public CompanyDto editCompany(CompanyDto companyDto) {
		try {
			companyRepo.save(entityDtoMapper.convertToEntity(companyDto));
			for(SSFileStorage ssFileStorage: fileStorageRepo.findByCompanyId(companyDto.getCompanyId())) {
				fileStorageRepo.deleteById(ssFileStorage.getFileStorageId());
			}
			for(SSFileStorage file : companyDto.getFilesList()) {
				file.setCompanyId(companyDto.getCompanyId());
				fileStorageRepo.save(file);
			}
			companyDto.setErrCode(200);
			companyDto.setErrString("Success");
		} catch (ParseException e) {
			companyDto.setErrCode(201);
			companyDto.setErrString("Failed");
			e.printStackTrace();
		}
		
		return companyDto;
	}

	@Override
	public List<CompanyDto> listCompany() {
		List<CompanyDto> companyListDto = new ArrayList<CompanyDto>();
		
		for(Company company : companyRepo.findAll()) {
			companyListDto.add(entityDtoMapper.convertToDto(company));
		}
		return companyListDto;
	}

	@Override
	public CompanyDto getCompanyDetails(CompanyDto companyDto) {
		CompanyDto company = entityDtoMapper.convertToDto(companyRepo.findById(companyDto.getCompanyId()).get());
		List<SSFileStorage> ssFileStorageList = new ArrayList<SSFileStorage>();
		List<SSPartners> partnerList= new ArrayList<SSPartners>();
		List<SSEmployee> employeeList= new ArrayList<SSEmployee>();
		
		for(SSFileStorage ssFileStorage: fileStorageRepo.findByCompanyId(companyDto.getCompanyId())) {
			ssFileStorageList.add(ssFileStorage);
		}
		
		for(SSPartners partner : ssPartnersRepo.findByCompanyId(companyDto.getCompanyId())) {
			partnerList.add(partner);
		}
		
		for(SSEmployee employee : ssEmployeeRepo.findByCompanyId(companyDto.getCompanyId())) {
			employeeList.add(employee);
		}
		
		company.setFilesList(ssFileStorageList);
		company.setEmployeeList(employeeList);
		company.setPartnerList(partnerList);
		return company;
	}

	@Override
	public CompanyDto deleteCompany(CompanyDto companyDto) {
		List<Integer> idList = new ArrayList<Integer>();
		try {
			for(SSFileStorage ssFileStorage: fileStorageRepo.findByCompanyId(companyDto.getCompanyId())) {
				idList.add(ssFileStorage.getFileStorageId());
			}
			fileStorageRepo.deleteAllById(idList);
			System.out.println(1);
			for(SSPartners partner : ssPartnersRepo.findByCompanyId(companyDto.getCompanyId())) {
				idList.add(partner.getPartnerId());
			}
			System.out.println(2);
			ssPartnersRepo.deleteAllById(idList);
//			ssPartnersRepo.deleteByCompanyId(companyDto.getCompanyId());
			
			for(SSEmployee employee : ssEmployeeRepo.findByCompanyId(companyDto.getCompanyId())) {
				idList.add(employee.getEmployeeId());
			}
			ssEmployeeRepo.deleteAllById(idList);
			System.out.println(3);
			companyRepo.deleteById(companyDto.getCompanyId());	
			companyDto.setErrCode(200);
			companyDto.setErrString("Success");
		} catch (Exception e) {
			e.printStackTrace();
			companyRepo.deleteById(companyDto.getCompanyId());	
			companyDto.setErrCode(251);
			companyDto.setErrString("Failure");
		}
		
		return companyDto;
	}
	
	@Override
	public SSFileStorage getFileDetail(SSFileStorage ssFileStorage) {
		SSFileStorage fileStorage = fileStorageRepo.findById(ssFileStorage.getFileStorageId()).get();
		return fileStorage;
	}

	@Override
	public List<SSFileStorage> getFileDetailList(List<SSFileStorage> fileIdList) {
		List<Integer> fileId = new ArrayList<Integer>();
		
		for(SSFileStorage fileStorage : fileIdList) {
			fileId.add(fileStorage.getFileStorageId());
		}
		List<SSFileStorage> fileList = fileStorageRepo.findByFileStorageIdIn(fileId); 
		return fileList;
	}

	@Override
	public List<CompanyDto> listCompanyForUser(CompanyDto companyDto) {
		List<CompanyDto> companyListDto = new ArrayList<CompanyDto>();
		
		for(Company company : companyRepo.findByUserId(companyDto.getUserId())) {
			
			CompanyDto userCompanyDto = entityDtoMapper.convertToDto(company);
			List<SSFileStorage> ssFileStorageList = new ArrayList<SSFileStorage>();
			List<SSPartners> partnerList= new ArrayList<SSPartners>();
			List<SSEmployee> employeeList= new ArrayList<SSEmployee>();
			
			for(SSFileStorage ssFileStorage: fileStorageRepo.findByCompanyId(companyDto.getCompanyId())) {
				ssFileStorageList.add(ssFileStorage);
			}
			
			for(SSPartners partner : ssPartnersRepo.findByCompanyId(companyDto.getCompanyId())) {
				partnerList.add(partner);
			}
			
			for(SSEmployee employee : ssEmployeeRepo.findByCompanyId(companyDto.getCompanyId())) {
				employeeList.add(employee);
			}
			
			userCompanyDto.setFilesList(ssFileStorageList);
			userCompanyDto.setEmployeeList(employeeList);
			userCompanyDto.setPartnerList(partnerList);
			companyListDto.add(userCompanyDto);
		}
		return companyListDto;
	}

	@Override
	public SSCompanyListDto createSSCompany(SSCompanyListDto SSCompanyListDto) {
		SSCompanyList SSCompanyListRtn = new SSCompanyList();
		try {
			SSCompanyListRtn = SSCompanyListRepo.save(entityDtoMapper.convertToEntity(SSCompanyListDto));
			SSCompanyListDto.setErrorCode(200);
			SSCompanyListDto.setErrorMessage("Success");
		} catch (Exception e) {
			SSCompanyListDto.setErrorCode(251);
			SSCompanyListDto.setErrorMessage("Failure");
		}
		return SSCompanyListDto;
	}

	@Override
	public SSCompanyListDto editSSCompany(SSCompanyListDto ssCompanyListDto) {
		
		return null;
	}

	@Override
	public SSCompanyListDto getSSCompanyDetails(SSCompanyListDto ssCompanyListDto) {
		
		return null;
	}

	@Override
	public List<SSCompanyListDto> listSSCompany(SSCompanyListDto ssCompanyListDto) {
		List<SSCompanyListDto> companyDtoList = new ArrayList<SSCompanyListDto>();
		List<SSCompanyList> companyList = new ArrayList<SSCompanyList>();
		
		if(ssCompanyListDto.isGetAll()) {
			companyList = SSCompanyListRepo.findAllByOrderByCompanyListId();
		}else {
			companyList = SSCompanyListRepo.findByCategoryId(ssCompanyListDto.getCategoryId());
		}
		
		for(SSCompanyList company : companyList) {
			companyDtoList.add(entityDtoMapper.convertToDto(company));
		}
		return companyDtoList;
	}

	@Override
	public SSCompanyListDto deleteSSCompany(SSCompanyListDto ssCompanyListDto) {
		try {
			SSCompanyListRepo.deleteById(ssCompanyListDto.getCompanyListId());
			ssCompanyListDto.setErrorCode(200);
			ssCompanyListDto.setErrorMessage("Success");
		} catch (Exception e) {
			ssCompanyListDto.setErrorCode(251);
			ssCompanyListDto.setErrorMessage("Failure");
		}
		return ssCompanyListDto;
	}

	@Override
	public SSVisaDto createSSVisa(SSVisaDto ssVisaDto) {
		SSVisaDto visaDto = new SSVisaDto();
		
		try {
			visaDto = entityDtoMapper.convertToDto(ssVisaRepo.save(entityDtoMapper.convertToEntity(ssVisaDto)));
			visaDto.setErrCode(200);
			visaDto.setErrMessage("Success");
		} catch (ParseException e) {
			visaDto.setErrCode(250);
			visaDto.setErrMessage("Failure");
			e.printStackTrace();
		}
		
		return visaDto;
	}

	@Override
	public List<SSVisaDto> listSSVisa(SSVisaDto ssVisaDto) {
		List<SSVisaDto> visaDtoList = new ArrayList<SSVisaDto>();
		List<SSVisa> visaList = new ArrayList<SSVisa>();
		int srNum = 0;
		
//		if(ssVisaDto.isFilterByDate()) {
//			visaList = ssVisaRepo.findByVisaCategoryIdAndApplicationDateBetweenOrderBySsVisaIdAsc(ssVisaDto.getVisaCategoryId(), ssVisaDto.getStartDate(), ssVisaDto.getEndDate());
//		}else {
//			visaList = ssVisaRepo.findByVisaCategoryIdOrderBySsVisaIdAsc(ssVisaDto.getVisaCategoryId());
//		}

		if(ssVisaDto.isGetAll()) {
			visaList = ssVisaRepo.findByVisaTypeNumberOrderBySsVisaIdDesc(ssVisaDto.getVisaTypeNumber());
		}else {
			visaList = ssVisaRepo.findByVisaCategoryIdAndVisaTypeNumberOrderBySsVisaIdDesc(ssVisaDto.getVisaCategoryId(), ssVisaDto.getVisaTypeNumber());
		}
		
		for(SSVisa ssVisa : visaList) {
			srNum++;
			SSVisaDto visaDto = entityDtoMapper.convertToDto(ssVisa);
			visaDto.setSerialNumber(srNum);
			visaDtoList.add(visaDto);
		}
		return visaDtoList;
	}

	@Override
	public SSVisaDto deleteSSVisa(SSVisaDto ssVisaDto) {
		
		try {
			ssVisaRepo.deleteById(ssVisaDto.getSsVisaId());
			ssVisaDto.setErrCode(200);
			ssVisaDto.setErrMessage("Success");
		} catch (Exception e) {
			ssVisaDto.setErrCode(250);
			ssVisaDto.setErrMessage("Failure");
		}
		
		return ssVisaDto;
	}

	@Override
	public SSVisaDto createSSVisaCategory(SSVisaDto ssVisaDto) {
		SSVisaCategory visaCategory = new SSVisaCategory();
		visaCategory.setVisaCategoryId(ssVisaDto.getVisaCategoryId());
		visaCategory.setVisaCategory(ssVisaDto.getVisaCategory());
		visaCategory.setVisaTypeNumber(ssVisaDto.getVisaTypeNumber());
		
		try {
			ssVisaCategoryRepo.save(visaCategory);
			ssVisaDto.setErrCode(200);
			ssVisaDto.setErrMessage("Sucess");
		} catch (Exception e) {
			ssVisaDto.setErrCode(283);
			ssVisaDto.setErrMessage("Failure");
		}
		return ssVisaDto;
	}

	@Override
	public List<SSVisaDto> listSSVisaCategory(SSVisaDto ssVisaDto) {
		List<SSVisaDto> listVisa = new ArrayList<SSVisaDto>();
		
		for(SSVisaCategory visaCategory : ssVisaCategoryRepo.findByVisaTypeNumber(ssVisaDto.getVisaTypeNumber())) {
			SSVisaDto visa = new SSVisaDto();
			visa.setVisaCategoryId(visaCategory.getVisaCategoryId());
			visa.setVisaCategory(visaCategory.getVisaCategory());
			listVisa.add(visa);
		}
		return listVisa;
	}

	@Override
	public SSVisaDto deleteSSVisaCategory(SSVisaDto ssVisaDto) {
		ssVisaCategoryRepo.deleteById(ssVisaDto.getVisaCategoryId());
		return ssVisaDto;
	}

	@Override
	public SSTourPackageDto createTourPackage(SSTourPackageDto ssTourPackageDto) {
		
		try {
			SSTourPackage ssTourPackage = ssTourPackageRepo.save(entityDtoMapper.convertToEntity(ssTourPackageDto));
			
			for(SSTourItenaryDto ssTourItenaryDto : ssTourPackageDto.getTourItenaryList()) {
				ssTourItenaryDto.setSsTourPackageId(ssTourPackage.getSsTourPackageId());
				SSTourItenary ssTourItenary = ssTourItenaryRepo.save(entityDtoMapper.convertToEntity(ssTourItenaryDto));
				for(SSTourAttraction ssTourAttraction : ssTourItenaryDto.getTourAttractionList()) {
					ssTourAttraction.setSsTourItenaryId(ssTourItenary.getSsTourItenaryId());
					ssTourAttractionRepo.save(ssTourAttraction);
				}
			}
			
			ssTourPackageDto.setErrorCode(200);
			ssTourPackageDto.setErrorMessage("Success");
		} catch (ParseException e) {
			ssTourPackageDto.setErrorCode(251);
			ssTourPackageDto.setErrorMessage("Failure");
			e.printStackTrace();
		}
		return ssTourPackageDto;
	}

	@Override
	public SSTourPackageDto deleteTourPackage(SSTourPackageDto ssTourPackageDto) {
		
		return null;
	}

	@Override
	public SSTourPackageDto editTourPackage(SSTourPackageDto ssTourPackageDto) {
		
		return null;
	}

	@Override
	public SSTourPackageDto getTourPackageDetails(SSTourPackageDto ssTourPackageDto) {
		SSTourPackageDto tourDto = new SSTourPackageDto();
		
		tourDto = entityDtoMapper.convertToDto(ssTourPackageRepo.findById(ssTourPackageDto.getSsTourPackageId()).get());
		
		List<SSTourItenaryDto> itenaryListDto = new ArrayList<SSTourItenaryDto>();
		
		for(SSTourItenary ssTourItenary : ssTourItenaryRepo.findBySsTourPackageId(tourDto.getSsTourPackageId())) {
			SSTourItenaryDto itenary = new SSTourItenaryDto();
			
			itenary = entityDtoMapper.convertToDto(ssTourItenary);
			
			List<SSTourAttraction> tourAttraction = new ArrayList<SSTourAttraction>();
			
			for(SSTourAttraction ssTourAttraction : ssTourAttractionRepo.findBySsTourItenaryId(ssTourItenary.getSsTourItenaryId())) {
				tourAttraction.add(ssTourAttraction);
			}
			itenary.setTourAttractionList(tourAttraction);
			
			itenaryListDto.add(itenary);
		}
		tourDto.setTourItenaryList(itenaryListDto);
		return tourDto;
	}

	@Override
	public List<SSTourPackageDto> listTourPackage(SSTourPackageDto ssTourPackageDto) {
		List<SSTourPackageDto> listTours = new ArrayList<SSTourPackageDto>();
		
		for(SSTourPackage tourPackage : ssTourPackageRepo.findAll()) {
			listTours.add(entityDtoMapper.convertToDto(tourPackage));
		}
		return listTours;
	}
}
