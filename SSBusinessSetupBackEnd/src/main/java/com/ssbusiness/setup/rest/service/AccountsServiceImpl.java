package com.ssbusiness.setup.rest.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.Random;

//import javax.mail.Message;
//import javax.mail.MessagingException;
//import javax.mail.PasswordAuthentication;
//import javax.mail.Session;
//import javax.mail.Transport;
//import javax.mail.internet.InternetAddress;
//import javax.mail.internet.MimeMessage;

import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ssbusiness.setup.entity.StartingNumber;
import com.ssbusiness.setup.common.EntityDtoMapper;
import com.ssbusiness.setup.dto.CompanyEmployeeDto;
import com.ssbusiness.setup.dto.DailyEntryDto;
import com.ssbusiness.setup.dto.DailyWorkDto;
import com.ssbusiness.setup.dto.DailyWorkReportDto;
import com.ssbusiness.setup.dto.EmailDto;
import com.ssbusiness.setup.dto.ExpiringDocumentDto;
import com.ssbusiness.setup.dto.ReceiveMoneyDto;
import com.ssbusiness.setup.dto.SSCategoryDto;
import com.ssbusiness.setup.dto.SSContactDto;
import com.ssbusiness.setup.dto.SSDataEntryDto;
import com.ssbusiness.setup.dto.SSInventoryDto;
import com.ssbusiness.setup.dto.SSInvoiceDto;
import com.ssbusiness.setup.dto.SSPurchaseDto;
import com.ssbusiness.setup.dto.SSTourDto;
import com.ssbusiness.setup.dto.SSTourInvoiceDto;
import com.ssbusiness.setup.dto.SSWorkCategoryDto;
import com.ssbusiness.setup.dto.SpendMoneyDto;
import com.ssbusiness.setup.dto.VehicleDto;
import com.ssbusiness.setup.entity.Company;
import com.ssbusiness.setup.entity.CompanyEmployee;
import com.ssbusiness.setup.entity.CompanyName;
import com.ssbusiness.setup.entity.ContactDetails;
import com.ssbusiness.setup.entity.DailyEntry;
import com.ssbusiness.setup.entity.DailyWork;
import com.ssbusiness.setup.entity.ReceiveMoney;
import com.ssbusiness.setup.entity.SSCategory;
import com.ssbusiness.setup.entity.SSContact;
import com.ssbusiness.setup.entity.SSDataEntry;
import com.ssbusiness.setup.entity.SSFileStorage;
import com.ssbusiness.setup.entity.SSInventory;
import com.ssbusiness.setup.entity.SSInvoice;
import com.ssbusiness.setup.entity.SSItemDetail;
import com.ssbusiness.setup.entity.SSPurchase;
import com.ssbusiness.setup.entity.SSPurchaseCategory;
import com.ssbusiness.setup.entity.SSTicketList;
import com.ssbusiness.setup.entity.SSTour;
import com.ssbusiness.setup.entity.SSTourInvoice;
import com.ssbusiness.setup.entity.SSTourInvoiceItem;
import com.ssbusiness.setup.entity.SSWorkCategory;
import com.ssbusiness.setup.entity.SpendMoney;
import com.ssbusiness.setup.entity.Vehicle;
import com.ssbusiness.setup.entity.WorkDetails;
import com.ssbusiness.setup.repo.CompanyEmployeeRepo;
import com.ssbusiness.setup.repo.CompanyNameRepo;
import com.ssbusiness.setup.repo.CompanyRepo;
import com.ssbusiness.setup.repo.ContactDetailsRepo;
import com.ssbusiness.setup.repo.DailyEntryRepo;
import com.ssbusiness.setup.repo.DailyWorkRepo;
import com.ssbusiness.setup.repo.FileStorageRepo;
import com.ssbusiness.setup.repo.ReceiveMoneyRepo;
import com.ssbusiness.setup.repo.SSCategoryRepo;
import com.ssbusiness.setup.repo.SSContactRepo;
import com.ssbusiness.setup.repo.SSDataEntryRepo;
import com.ssbusiness.setup.repo.SSInventoryRepo;
import com.ssbusiness.setup.repo.SSInvoiceRepo;
import com.ssbusiness.setup.repo.SSItemDetailRepo;
import com.ssbusiness.setup.repo.SSPurchaseCategoryRepo;
import com.ssbusiness.setup.repo.SSPurchaseRepo;
import com.ssbusiness.setup.repo.SSTicketListRepo;
import com.ssbusiness.setup.repo.SSTourInvoiceItemRepo;
import com.ssbusiness.setup.repo.SSTourInvoiceRepo;
import com.ssbusiness.setup.repo.SSTourRepo;
import com.ssbusiness.setup.repo.SSVisaRepo;
import com.ssbusiness.setup.repo.SSWorkCategoryRepo;
import com.ssbusiness.setup.repo.SpendMoneyRepo;
import com.ssbusiness.setup.repo.StartingNumberRepo;
import com.ssbusiness.setup.repo.VehicleRepo;
import com.ssbusiness.setup.repo.WorkDetailsRepo;

@Service
public class AccountsServiceImpl implements AccountsService{

	@Autowired
	CompanyRepo companyRepo;
	
	@Autowired
	CompanyNameRepo companyNameRepo;
	
	@Autowired
	SSContactRepo ssContactRepo;
	
	@Autowired
	SSTourInvoiceRepo ssTourInvoiceRepo;
	
	@Autowired
	DailyEntryRepo dailyEntryRepo;
	
	@Autowired
	SSTourInvoiceItemRepo ssTourInvoiceItemRepo;
	
	@Autowired
	CompanyEmployeeRepo companyEmployeeRepo;
	
	@Autowired
	SSInventoryRepo ssInventoryRepo;
	
	@Autowired
	SSTicketListRepo ssTicketListRepo;
	
	@Autowired
	ContactDetailsRepo contactDetailsRepo;
	
	@Autowired
	SSTourRepo ssTourRepo;
	
	@Autowired
	VehicleRepo vehicleRepo;
	
	@Autowired
	SSItemDetailRepo ssItemDetailRepo;

	@Autowired
	SSCategoryRepo ssCategoryRepo;
	
	@Autowired
	DailyWorkRepo dailyWorkRepo;
	
	@Autowired
	WorkDetailsRepo workDetailsRepo;
	
	@Autowired
	SSPurchaseRepo ssPurchaseRepo;
	
	@Autowired
	SSDataEntryRepo ssDataEntryRepo;
	
	@Autowired
	SSPurchaseCategoryRepo ssPurchaseCategoryRepo;
	
	@Autowired
	SSWorkCategoryRepo ssWorkCategoryRepo;
	
	@Autowired
	SpendMoneyRepo spendMoneyRepo;
	
	@Autowired
	ReceiveMoneyRepo receiveMoneyRepo;
	
	@Autowired
	SSInvoiceRepo ssInvoiceRepo;
	
	@Autowired
	StartingNumberRepo startingNumberRepo;
	
	@Autowired
	FileStorageRepo ssFileStorageRepo;
	
	@Autowired
	EntityDtoMapper entityDtoMapper;
	
	@Override
	public SSInvoiceDto createInvoice(SSInvoiceDto ssInvoiceDto) throws Exception {
		StartingNumber startingInvoiceNumber = startingNumberRepo.findById(3).get();
		int lastInvoiceNumber = startingInvoiceNumber.getInvoiceNumber();
		lastInvoiceNumber = lastInvoiceNumber + 1;
		startingInvoiceNumber.setInvoiceNumber(lastInvoiceNumber);
		startingNumberRepo.save(startingInvoiceNumber);
		String invoiceNumber = "INVPT"+String.format("%05d", lastInvoiceNumber);
		
		try {
			SSInvoice invoice = ssInvoiceRepo.save(entityDtoMapper.convertToEntity(ssInvoiceDto));
			invoice.setInvoiceNumber(invoiceNumber);
			float totalAmount = 0;
			for(SSItemDetail itemDetail : ssInvoiceDto.getItemList()) {
				float amount = 0;
				itemDetail.setItemCategory(1);
				itemDetail.setItemCategoryId(invoice.getInvoiceId());
				amount = (itemDetail.getItemQty() * itemDetail.getUnitPrice()) - itemDetail.getDisPer();
				amount = ((amount * itemDetail.getTaxRate()) /100) + amount;
				totalAmount = totalAmount + amount; 
				itemDetail.setAmount(amount);
				ssItemDetailRepo.save(itemDetail);
			}
			invoice.setTotalAmount(totalAmount);
			ssInvoiceRepo.save(invoice);
			ssInvoiceDto.setErrCode(200);
			ssInvoiceDto.setErrMessage("Success");
		} catch (Exception e) {
			e.printStackTrace();
			ssInvoiceDto.setErrCode(210);
			ssInvoiceDto.setErrMessage("Something Went Wrong ...!");
		}
		return ssInvoiceDto;
	}

	@Override
	public List<SSInvoiceDto> listInvoice(SSInvoiceDto ssInvoiceDto) throws Exception {
		List<SSInvoiceDto> ssInvoiceList = new ArrayList<SSInvoiceDto>();
		int srNumber = 0;
		List<SSInvoice> ssInvoice;
		
		if(ssInvoiceDto.isGetAll()) {
			ssInvoice = ssInvoiceRepo.findAllByOrderByInvoiceIdDesc();
		}else {
			ssInvoice = ssInvoiceRepo.findByCategoryIdOrderByInvoiceIdDesc(ssInvoiceDto.getCategoryId());
		}
		try {
			for(SSInvoice SSInvoice : ssInvoice) {
				List<SSItemDetail> itemList = new ArrayList<SSItemDetail>();
				for(SSItemDetail itemDetail : ssItemDetailRepo.findByItemCategoryAndItemCategoryId(1, SSInvoice.getInvoiceId())) {
					itemList.add(itemDetail);
				}
				
				SSInvoiceDto invoiceDto = entityDtoMapper.convertToDto(SSInvoice);
				srNumber++;
				invoiceDto.setSrNumber(srNumber);
				invoiceDto.setItemList(itemList);	
				ssInvoiceList.add(invoiceDto);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ssInvoiceList;
	}

	@Override
	public SpendMoneyDto createSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception {
		
		try {
			SpendMoney spendMoney = spendMoneyRepo.save(entityDtoMapper.convertToEntity(spendMoneyDto));
			float totalAmount = 0;
			
			for(SSItemDetail itemDetail : spendMoneyDto.getItemList()) {
				itemDetail.setItemCategory(2);
				itemDetail.setItemCategoryId(spendMoney.getSpendMoneyId());
//				float amount = (itemDetail.getItemQty() * itemDetail.getUnitPrice()) - itemDetail.getDisPer() + itemDetail.getTaxRate();
//				itemDetail.setAmount(amount);
//				totalAmount = totalAmount + amount;
				ssItemDetailRepo.save(itemDetail);
			}	
			saveFileDetails(1, spendMoney.getSpendMoneyId(), spendMoneyDto.getFileList());
			spendMoney.setTotalAmount(totalAmount);
			spendMoneyRepo.save(spendMoney);
			spendMoneyDto.setErrCode(200);
			spendMoneyDto.setErrMessage("Success");
		} catch (Exception e) {
			spendMoneyDto.setErrCode(210);
			spendMoneyDto.setErrMessage("Failure");
		}
		
		return spendMoneyDto;
	}

	@Override
	public List<SpendMoneyDto> listSpendMoney(SpendMoneyDto spendMoneyIpt) throws Exception {
		List<SpendMoneyDto> spendMoneyDtoList = new ArrayList<SpendMoneyDto>();
	
		List<SpendMoney> spendMoneylist = new ArrayList<SpendMoney>();
		
		if(spendMoneyIpt.isGetAll()) {
			if(spendMoneyIpt.isDateFilter()) {
				spendMoneylist = spendMoneyRepo.findBySpentDateBetweenOrderBySpentDateDesc(spendMoneyIpt.getStartDate(), spendMoneyIpt.getEndDate());
			}else {
				spendMoneylist = spendMoneyRepo.findAllByOrderBySpentDate();
			}
		}else {
			if(spendMoneyIpt.isDateFilter()) {
				spendMoneylist = spendMoneyRepo.findByCategoryIdAndSpentDateBetweenOrderBySpentDateDesc(spendMoneyIpt.getCategoryId(), spendMoneyIpt.getStartDate(), spendMoneyIpt.getEndDate());
			}else {
				spendMoneylist = spendMoneyRepo.findByCategoryIdOrderBySpentDate(spendMoneyIpt.getCategoryId());
			}
		}
		
		for(SpendMoney spendMoney : spendMoneylist) {
			List<SSItemDetail> itemList = new ArrayList<SSItemDetail>();
			for(SSItemDetail itemDetail : ssItemDetailRepo.findByItemCategoryAndItemCategoryId(2, spendMoney.getSpendMoneyId())) {
				itemList.add(itemDetail);
			}
			SpendMoneyDto spendMoneyDto = entityDtoMapper.convertToDto(spendMoney);
			spendMoneyDto.setItemList(itemList);
			spendMoneyDtoList.add(spendMoneyDto);
		}
		return spendMoneyDtoList;
	}

	@Override
	public ReceiveMoneyDto createReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception {
		
		try {
			ReceiveMoney receiveMoney = receiveMoneyRepo.save(entityDtoMapper.convertToEntity(receiveMoneyDto));
			float totalAmount = 0;
			
			for(SSItemDetail itemDetail : receiveMoneyDto.getItemList()) {
				itemDetail.setItemCategory(3);
				itemDetail.setItemCategoryId(receiveMoney.getReceiveMoneyId());
//				float amount = (itemDetail.getItemQty() * itemDetail.getUnitPrice()) - itemDetail.getDisPer() + itemDetail.getTaxRate();
//				itemDetail.setAmount(amount);
//				totalAmount = totalAmount + amount;
				ssItemDetailRepo.save(itemDetail);
			}	
			saveFileDetails(2, receiveMoney.getReceiveMoneyId(), receiveMoneyDto.getFileList());
			receiveMoney.setTotalAmount(totalAmount);
			receiveMoneyRepo.save(receiveMoney);
			receiveMoneyDto.setErrCode(200);
			receiveMoneyDto.setErrMessage("Success");
		} catch (Exception e) {
			receiveMoneyDto.setErrCode(210);
			receiveMoneyDto.setErrMessage("Failure");
		}
		return receiveMoneyDto;
	}

	@Override
	public List<ReceiveMoneyDto> listReceiveMoney(ReceiveMoneyDto receiveMoneyIpt) throws Exception {
		List<ReceiveMoneyDto> receiveMoneyList = new ArrayList<ReceiveMoneyDto>();
		List<ReceiveMoney> recMoney = new ArrayList<ReceiveMoney>();
		
		if(receiveMoneyIpt.isGetAll()) {
			if(receiveMoneyIpt.isDateFilter()) {
				recMoney = receiveMoneyRepo.findByReceivedOnBetweenOrderByReceivedOnDesc(receiveMoneyIpt.getStartDate(), receiveMoneyIpt.getEndDate());
			}else {
				recMoney = receiveMoneyRepo.findAllByOrderByReceivedOn();	
			}
		}else {
			if(receiveMoneyIpt.isDateFilter()) {
				recMoney = receiveMoneyRepo.findByCategoryIdAndReceivedOnBetweenOrderByReceivedOnDesc(receiveMoneyIpt.getCategoryId(), receiveMoneyIpt.getStartDate(), receiveMoneyIpt.getEndDate());
			}else {
				recMoney = receiveMoneyRepo.findByCategoryIdOrderByReceivedOn(receiveMoneyIpt.getCategoryId());	
			}
		}
		
		for(ReceiveMoney receiveMoney : recMoney) {
			List<SSItemDetail> itemList = new ArrayList<SSItemDetail>();
			for(SSItemDetail itemDetail : ssItemDetailRepo.findByItemCategoryAndItemCategoryId(3, receiveMoney.getReceiveMoneyId())) {
				itemList.add(itemDetail);
			}
//			System.out.println(receiveMoney.toString());
			ReceiveMoneyDto receiveMoneyRtn = entityDtoMapper.convertToDto(receiveMoney);
			receiveMoneyRtn.setItemList(itemList);
			receiveMoneyList.add(receiveMoneyRtn);
		}
		return receiveMoneyList;
	}

	@Override
	public ReceiveMoneyDto getReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception {
		ReceiveMoneyDto receiveMoney = entityDtoMapper.convertToDto(receiveMoneyRepo.findById(receiveMoneyDto.getReceiveMoneyId()).get());
		List<SSItemDetail> itemList = new ArrayList<SSItemDetail>();
		
		if(receiveMoney == null) {
			
		}else {
			for(SSItemDetail itemDetail : ssItemDetailRepo.findByItemCategoryAndItemCategoryId(3, receiveMoneyDto.getReceiveMoneyId())) {
				itemList.add(itemDetail);
			}
			receiveMoney.setFileList(ssFileStorageRepo.findByCategoryTypeAndCategoryId(2, receiveMoney.getReceiveMoneyId()));
		}
		receiveMoney.setItemList(itemList);
		return receiveMoney;
	}

	@Override
	public SpendMoneyDto getSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception {
		SpendMoneyDto spendMoney = entityDtoMapper.convertToDto(spendMoneyRepo.findById(spendMoneyDto.getSpendMoneyId()).get());
		List<SSItemDetail> itemList = new ArrayList<SSItemDetail>();
		
		if(spendMoney == null) {
			
		}else {
			for(SSItemDetail itemDetail : ssItemDetailRepo.findByItemCategoryAndItemCategoryId(2, spendMoneyDto.getSpendMoneyId())) {
				itemList.add(itemDetail);
			}
			spendMoney.setFileList(ssFileStorageRepo.findByCategoryTypeAndCategoryId(1, spendMoney.getSpendMoneyId()));
		}
		spendMoney.setItemList(itemList);
		return spendMoney;
	}

	@Override
	public SSInvoiceDto getInvoice(SSInvoiceDto ssInvoiceDto) throws Exception {
		SSInvoiceDto ssInvoice = entityDtoMapper.convertToDto(ssInvoiceRepo.findById(ssInvoiceDto.getInvoiceId()).get());
		List<SSItemDetail> itemList = new ArrayList<SSItemDetail>();
		
		if(ssInvoice == null) {
		}else {
			System.out.println(ssInvoice.getInvoiceId());
			for(SSItemDetail itemDetail : ssItemDetailRepo.findByItemCategoryAndItemCategoryId(1, ssInvoiceDto.getInvoiceId())) {
				itemList.add(itemDetail);
			}
		}
		ssInvoice.setItemList(itemList);
		return ssInvoice;
	}

	@Override
	public SSInvoiceDto editInvoice(SSInvoiceDto ssInvoiceDto) throws Exception {
		
		try {
			SSInvoice invoice = ssInvoiceRepo.save(entityDtoMapper.convertToEntity(ssInvoiceDto));
			float totalAmount = 0;
			for(SSItemDetail itemDetail : ssInvoiceDto.getItemList()) {
				float amount = 0;
				itemDetail.setItemCategory(1);
				itemDetail.setItemCategoryId(invoice.getInvoiceId());
				amount = (itemDetail.getItemQty() * itemDetail.getUnitPrice()) - itemDetail.getDisPer();
				amount = ((amount * itemDetail.getTaxRate()) /100) + amount;
				totalAmount = totalAmount + amount; 
				itemDetail.setAmount(amount);
				ssItemDetailRepo.save(itemDetail);
			}
			invoice.setTotalAmount(totalAmount);
			ssInvoiceRepo.save(invoice);
			ssInvoiceDto.setErrCode(200);
			ssInvoiceDto.setErrMessage("Success");
		} catch (Exception e) {
			e.printStackTrace();
			ssInvoiceDto.setErrCode(210);
			ssInvoiceDto.setErrMessage("Something Went Wrong ...!");
		}
		return ssInvoiceDto;
	}
	
	@Override
	public SpendMoneyDto editSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception {
		
		for(WorkDetails wd : workDetailsRepo.findAll()) {
			BigDecimal dis = new BigDecimal(wd.getTotalBalance()).setScale(2, RoundingMode.HALF_UP);
			wd.setTotalBalance(dis.floatValue());
			workDetailsRepo.save(wd);
		}
		return null;
	}
	
	@Override
	public ReceiveMoneyDto editReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception {
		
		return null;
	}

	@Override
	public DailyWorkDto createDailyWork(DailyWorkDto dailyWorkDto) throws Exception {
		
		DailyWork dailyWork = dailyWorkRepo.save(entityDtoMapper.convertToEntity(dailyWorkDto));
		
		if(dailyWork.isTopUp()) {
			
		}else {
			dailyWorkDto.setDailyWorkId(dailyWork.getDailyWorkId());
			saveWorkdetails(dailyWorkDto, dailyWorkDto.getWorkDetailsList());	
		}
		
		dailyWorkDto.setErrCode(200);
		dailyWorkDto.setErrMessage("Success");
		
		return dailyWorkDto;
	}

	@Override
	public List<DailyWorkDto> listDailyWork(DailyWorkDto dailyWorkDto) throws Exception {
		List<DailyWorkDto> dailyWorkListDto = new ArrayList<DailyWorkDto>();
		List<DailyWork> dailyWorkList = new ArrayList<DailyWork>();
		float totalBalance = 0;
		java.sql.Date sqlStartDate = null;
		java.sql.Date sqlEndDate = null;
		
		if(dailyWorkDto.isGetAll()) {
			if(dailyWorkDto.isDateFilter()) {
				sqlStartDate = new java.sql.Date(dailyWorkDto.getStartDate().getTime());
				sqlEndDate = new java.sql.Date(dailyWorkDto.getEndDate().getTime());
				dailyWorkList = dailyWorkRepo.findByWorkDateBetweenOrderByDailyWorkIdDesc(sqlStartDate, sqlEndDate);
			}else {
				dailyWorkList = dailyWorkRepo.findAllByOrderByWorkDate();
			}
		}else {
			if(dailyWorkDto.isDateFilter()) {
				sqlStartDate = new java.sql.Date(dailyWorkDto.getStartDate().getTime());
				sqlEndDate = new java.sql.Date(dailyWorkDto.getEndDate().getTime());
				dailyWorkList = dailyWorkRepo.findByWorkCategoryAndWorkDateBetweenOrderByDailyWorkIdDesc(dailyWorkDto.getWorkCategory(), sqlStartDate, sqlEndDate);
			}else {
				dailyWorkList = dailyWorkRepo.findByWorkCategoryOrderByDailyWorkId(dailyWorkDto.getWorkCategory());
			}
		}
		
		
		for(DailyWork dailyWork : dailyWorkList) {
			DailyWorkDto workDto = new DailyWorkDto();
			workDto = entityDtoMapper.convertToDto(dailyWork);
			if(dailyWork.isTopUp()) {
				totalBalance = totalBalance - dailyWork.getTotalAmount();
				List<WorkDetails> workDetailsList =  new ArrayList<WorkDetails>();
				WorkDetails wd = new WorkDetails();
//				wd.setAmount(dailyWork.getTotalAmount());
				wd.setTotalBalance(roundOffFloat(totalBalance));
				workDetailsList.add(wd);
				workDto.setWorkDetailsList(workDetailsList);
			}else {
				List<WorkDetails> workDetailsList = workDetailsRepo.findByDailyWorkIdOrderByWorkDetailsId(dailyWork.getDailyWorkId());
				List<WorkDetails> wdList = new ArrayList<WorkDetails>();
				for(WorkDetails wd : workDetailsList) {
					totalBalance = totalBalance + wd.getFinalAmount();
					wd.setTotalBalance(roundOffFloat(totalBalance));
					wdList.add(wd);
				}
				workDto.setWorkDetailsList(wdList);
			}
			dailyWorkListDto.add(workDto);
		}
		return dailyWorkListDto;
	}

	@Override
	public DailyWorkDto editDailyWork(DailyWorkDto dailyWorkDto) throws Exception {
		dailyWorkRepo.save(entityDtoMapper.convertToEntity(dailyWorkDto));

		List<WorkDetails> workListDb = workDetailsRepo.findByDailyWorkIdOrderByWorkDetailsId(dailyWorkDto.getDailyWorkId());
		workDetailsRepo.deleteAll(workListDb);
		saveWorkdetails(dailyWorkDto, dailyWorkDto.getWorkDetailsList());
		calculateTotalBalance(dailyWorkDto.getDailyWorkId(), dailyWorkDto.getWorkCategory());
		return null;
	}
	
	private void calculateTotalBalance(int dailyWorkId, int categoryId) {
		List<DailyWork> dailyWorkList = dailyWorkRepo.findByDailyWorkIdGreaterThanAndWorkCategoryOrderByDailyWorkId(dailyWorkId, categoryId);
		
		for(DailyWork dailyWork: dailyWorkList) {
			DailyWorkDto dailyWorkDto = entityDtoMapper.convertToDto(dailyWork);
			List<WorkDetails> workList = workDetailsRepo.findByDailyWorkIdOrderByWorkDetailsId(dailyWork.getDailyWorkId());
			saveWorkdetails(dailyWorkDto, workList);
		}
	}
	
	private boolean saveWorkdetails(DailyWorkDto dailyWorkDto, List<WorkDetails> workList) {
		DailyWork dailyWork = dailyWorkRepo.findFirstByDailyWorkIdLessThanAndWorkCategoryOrderByDailyWorkIdDesc(dailyWorkDto.getDailyWorkId(), dailyWorkDto.getWorkCategory());
		float totalAmount = 0, totalBalance = 0;
		if (dailyWork != null) {
			WorkDetails workDetail = workDetailsRepo.findFirstByDailyWorkIdOrderByWorkDetailsIdDesc(dailyWork.getDailyWorkId());
			if (workDetail != null) {
				totalBalance = workDetail.getTotalBalance();
			}
		}
		
		for(WorkDetails workDetails : workList) {
			workDetails.setDailyWorkId(dailyWorkDto.getDailyWorkId());
//			workDetails.setAmount(workDetails.getUnitPrice() * workDetails.getQuantity());
			
			float discountPer = 0;
			float discount = 0;
			if(workDetails.getDiscount() > 0) {
//				discountPer = (workDetails.getDiscount() / workDetails.getAmount()) * 100;
				BigDecimal disPer = new BigDecimal(discountPer).setScale(2, RoundingMode.HALF_UP);  
				workDetails.setDiscountPer(disPer.floatValue());
			}
			if(workDetails.getDiscountPer() > 0) {
//				discount = (workDetails.getAmount() * workDetails.getDiscountPer()  ) / 100;
				BigDecimal dis = new BigDecimal(discount).setScale(2, RoundingMode.HALF_UP);
				workDetails.setDiscount(dis.floatValue());
			}
			
//			float finalAmount = workDetails.getAmount() - workDetails.getDiscount();
//			workDetails.setFinalAmount(finalAmount);
//			totalAmount = totalAmount + finalAmount;
//			BigDecimal totalBal = new BigDecimal(totalBalance + finalAmount).setScale(2, RoundingMode.HALF_UP);
//			workDetails.setTotalBalance(totalBal.floatValue());
			workDetailsRepo.save(workDetails);
			totalBalance = workDetails.getTotalBalance();
		}
		
		return false;
	}

	private boolean checkWorkDetailsChanges(List<WorkDetails> dbWork, List<WorkDetails> edWork) {
		boolean changesDone = false;
		
		for(WorkDetails workDetailEd : edWork) {
			for(WorkDetails workDetailDb : dbWork) {
				if(workDetailEd.getWorkDetailsId() == workDetailDb.getWorkDetailsId()) {
					if(workDetailEd.getAmount() == workDetailDb.getAmount() &&
							workDetailEd.getQuantity() == workDetailDb.getQuantity() &&
							workDetailEd.getDiscount() == workDetailDb.getDiscount() &&
							workDetailEd.getDiscountPer() == workDetailDb.getDiscountPer()
							) {
						
					}else {
						changesDone = true;
					}
				}
			}
			
		}
		
		return changesDone;
	}
	
	@Override
	public DailyWorkDto getDailyWorkDetails(DailyWorkDto dailyWorkDto) throws Exception {
		dailyWorkDto = entityDtoMapper.convertToDto(dailyWorkRepo.findById(dailyWorkDto.getDailyWorkId()).get());
		List<WorkDetails> workDetailsList = workDetailsRepo.findByDailyWorkIdOrderByWorkDetailsId(dailyWorkDto.getDailyWorkId());
		
		dailyWorkDto.setWorkDetailsList(workDetailsList);
		
		return dailyWorkDto;
	}

	@Override
	public List<DailyWorkDto> listDailyWorkForAdmin(DailyWorkDto dailyWorkDto) throws Exception {
		List<DailyWorkDto> dailyWorkList = new ArrayList<DailyWorkDto>();
		
		for(SSWorkCategory ssWorkCategory : ssWorkCategoryRepo.findAll()) {
			DailyWorkDto dailyWork = new DailyWorkDto();
			dailyWork.setWorkCategory(ssWorkCategory.getCategoryId());
			List<DailyWorkDto> dailyWorkByCat = new ArrayList<DailyWorkDto>();
			dailyWorkByCat = listDailyWork(dailyWork);
			dailyWorkList.addAll(dailyWorkByCat);
		}
		return dailyWorkList;
	}

	private ExpiringDocumentDto getDocumentDetails(SSFileStorage fileStorage, int daysBetween) {
		ExpiringDocumentDto expDoc = new ExpiringDocumentDto();
		
		if(fileStorage.getCompanyId()==0) {
			
		}else {
			try {
				Company company = companyRepo.findByCompanyId(fileStorage.getCompanyId());	
				expDoc.setCompanyId(fileStorage.getCompanyId());
				if(company == null) {
					
				}
				else {
					expDoc.setCompanyName(company.getCompanyName());
				}
			}catch(Exception e) {
				System.out.println("Exception occurred");
			}
		}
		
		expDoc.setFileDescription(fileStorage.getFileDescription());
		expDoc.setFileExpiry(fileStorage.getFileExpiry());
		expDoc.setFileName(fileStorage.getFileName());
		expDoc.setFileType(fileStorage.getFileType());
		expDoc.setNofDaysToExpiry(daysBetween);
		return expDoc;
	}
	
	@Override
	public List<ExpiringDocumentDto> listExpiringDocuments(ExpiringDocumentDto expiringDocumentDto) {
		List<ExpiringDocumentDto> expDocsList = new ArrayList<ExpiringDocumentDto>();
		
		for(SSFileStorage fileStorage : ssFileStorageRepo.findAll()) {
			if(fileStorage.getFileExpiry() == null) {
				
			}else {
				Date dateModified = new Date(fileStorage.getFileExpiry().getTime());
		        int daysBetween = getExpiringDays(dateModified);
		        
		        if(daysBetween < 0) {
		        	if(expiringDocumentDto.getNofDaysToExpiry() == 0) {
		        		expDocsList.add(getDocumentDetails(fileStorage, daysBetween));
		        	}
		        }else if(daysBetween < expiringDocumentDto.getNofDaysToExpiry()) {
		        	expDocsList.add(getDocumentDetails(fileStorage, daysBetween));
		        }	
			}
		}
		
		return expDocsList;
	}
	
	int getExpiringDays(Date dateModified) {
        Date currentDate = Calendar.getInstance().getTime(); 
        LocalDateTime dateCreated = dateModified.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime today = currentDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();	      
        int daysBetween = (int) Duration.between(today, dateCreated).toDays();
		return daysBetween;
	}
	
	@Override
	@Transactional
	public SSWorkCategoryDto createWorkCategory(SSWorkCategoryDto ssWorkCategoryDto) throws Exception {
		try {
			SSWorkCategory workCategory = ssWorkCategoryRepo.save(entityDtoMapper.convertToEntity(ssWorkCategoryDto));
			DailyWork dailyWork = new DailyWork();
			dailyWork.setWorkCategory(workCategory.getCategoryId());
			dailyWork.setForWork("Opening Balance");
			dailyWork.setForWorkType("Opening Balance");
			dailyWork.setWorkDate(new java.sql.Date(System.currentTimeMillis()));
			dailyWork.setTotalAmount(workCategory.getOpeningBalance());
			dailyWork = dailyWorkRepo.save(dailyWork);
			WorkDetails work = new WorkDetails();
			work.setDailyWorkId(dailyWork.getDailyWorkId());
			work.setWorkCategory(workCategory.getCategoryId());
			work.setCategory("Opening Balance");
			work.setDescription("Opening Balance");
			work.setItem("Opening Balance");
			work.setRemarks("Opening Balance");
			work.setTotalBalance(workCategory.getOpeningBalance());
			workDetailsRepo.save(work);
			ssWorkCategoryDto.setErrCode(200);
			ssWorkCategoryDto.setErrMessage("Success");
		}catch (DataIntegrityViolationException e) {
			e.printStackTrace();
			ssWorkCategoryDto.setErrCode(210);
			ssWorkCategoryDto.setErrMessage("Something Went Wrong");
		}
		catch (Exception e) {
			e.printStackTrace();
			ssWorkCategoryDto.setErrCode(210);
			ssWorkCategoryDto.setErrMessage("Something Went Wrong");
		}
		return ssWorkCategoryDto;
	}

	@Override
	public List<SSWorkCategoryDto> listWorkCategory(SSWorkCategoryDto ssWorkCategoryDto) throws Exception {
		List<SSWorkCategoryDto> categoryList = new ArrayList<SSWorkCategoryDto>();
		
		for(SSWorkCategory workCategory : ssWorkCategoryRepo.findAll()) {
			categoryList.add(entityDtoMapper.convertToDto(workCategory));
		}
		return categoryList;
	}

	@Override
	public DailyWorkDto reCalculateTotalBalance(DailyWorkDto dailyWorkDto) {
		List<DailyWork> dailyWorkList = dailyWorkRepo.findByWorkCategoryOrderByDailyWorkId(dailyWorkDto.getWorkCategory());
		float totalBalance = 0;
		for(DailyWork dailyWork : dailyWorkList) {
			for(WorkDetails workDetail : workDetailsRepo.findByDailyWorkIdOrderByWorkDetailsId(dailyWork.getDailyWorkId())){
				workDetail.setFinalAmount(roundOffFloat(workDetail.getFinalAmount()));
				totalBalance = totalBalance + workDetail.getFinalAmount();
				workDetail.setTotalBalance(roundOffFloat(totalBalance));
				workDetailsRepo.save(workDetail);
			}
		}
		dailyWorkDto.setErrCode(200);
		return null;
	}
	
	private float roundOffFloat(float value) {
		BigDecimal dis = new BigDecimal(value).setScale(2, RoundingMode.HALF_UP);
		return dis.floatValue();
	}

	@Override
	public SSPurchaseDto createPurchase(SSPurchaseDto ssPurchaseDto) {
		try {
			SSPurchase ssPurchase = ssPurchaseRepo.save(entityDtoMapper.convertToEntity(ssPurchaseDto));
			saveFileDetails(3, ssPurchase.getPurchaseId(), ssPurchaseDto.getFileList());
			ssPurchaseDto.setErrCode(200);
			ssPurchaseDto.setErrMessage("Success");
		} catch (ParseException e) {
			ssPurchaseDto.setErrCode(283);
			ssPurchaseDto.setErrMessage("Failure");
			e.printStackTrace();
		}
		return ssPurchaseDto;
	}

	@Override
	public List<SSPurchaseDto> listPurchase(SSPurchaseDto ssPurchaseDto) {
		List<SSPurchaseDto> purchaseDtoList = new ArrayList<SSPurchaseDto>();
		List<SSPurchase> purchaseList = new ArrayList<SSPurchase>();
		float total = 0;
		if(ssPurchaseDto.isListAll() ){
			purchaseList = ssPurchaseRepo.findAllByOrderByPurchaseIdDesc();
		}else {
			purchaseList = ssPurchaseRepo.findByCategoryIdOrderByPurchaseIdDesc(ssPurchaseDto.getCategoryId());
		}
		
		for(SSPurchase purchase : purchaseList) {
			total = total + purchase.getPayment();
			purchase.setToatl(total);
			SSPurchaseDto purchaseDto = new SSPurchaseDto();
			purchaseDto = entityDtoMapper.convertToDto(purchase);
			purchaseDto.setFileList(ssFileStorageRepo.findByCategoryTypeAndCategoryId(3, purchase.getPurchaseId()));
			purchaseDtoList.add(purchaseDto);
		}
		return purchaseDtoList;
	}

	@Override
	public SSPurchaseDto deletePurchase(SSPurchaseDto ssPurchaseDto) {
		
		try {
			ssPurchaseRepo.deleteById(ssPurchaseDto.getPurchaseId());
			ssPurchaseDto.setErrCode(200);
			ssPurchaseDto.setErrMessage("Success");
		} catch (Exception e) {
			ssPurchaseDto.setErrCode(283);
			ssPurchaseDto.setErrMessage("Failure");
		}
		
		return ssPurchaseDto;
	}

	@Override
	public SSPurchaseDto createPurchaseCategory(SSPurchaseDto ssPurchaseDto) {
		SSPurchaseCategory purchaseCategory = new SSPurchaseCategory();
		
		purchaseCategory.setCategoryName(ssPurchaseDto.getCategoryName());
		try {
			ssPurchaseCategoryRepo.save(purchaseCategory);
			ssPurchaseDto.setErrCode(200);
			ssPurchaseDto.setErrMessage("Success");
		} catch (Exception e) {
			ssPurchaseDto.setErrCode(283);
			ssPurchaseDto.setErrMessage("Failure");
		}
		
		return ssPurchaseDto;
	}

	@Override
	public List<SSPurchaseDto> listPurchaseCategory(SSPurchaseDto SSPurchaseDto) {
		List<SSPurchaseDto> purchaseList = new ArrayList<SSPurchaseDto>();
		
		for(SSPurchaseCategory purchaseCategory : ssPurchaseCategoryRepo.findAll()) {
			SSPurchaseDto purchaseDto = new SSPurchaseDto();
			purchaseDto.setCategoryId(purchaseCategory.getPurchaseCategoryId());
			purchaseDto.setCategoryName(purchaseCategory.getCategoryName());
			purchaseList.add(purchaseDto);
		}
		
		return purchaseList;
	}

	@Override
	public SSPurchaseDto deletePurchaseCategory(SSPurchaseDto ssPurchaseDto) {
		try {
			ssPurchaseCategoryRepo.deleteById(ssPurchaseDto.getCategoryId());
			ssPurchaseDto.setErrCode(200);
			ssPurchaseDto.setErrMessage("Success");
		} catch (Exception e) {
			ssPurchaseDto.setErrCode(283);
			ssPurchaseDto.setErrMessage("Failure");
		}
		return ssPurchaseDto;
	}

	@Override
	public List<SSCategoryDto> listSSCategory(SSCategoryDto ssCategoryDto) {
		List<SSCategoryDto> categoryList = new ArrayList<SSCategoryDto>();
		
		for(SSCategory category : ssCategoryRepo.findByCategoryType(ssCategoryDto.getCategoryType())) {
			categoryList.add(entityDtoMapper.convertToDto(category));
		}
		return categoryList;
	}

	@Override
	public SSCategoryDto deleteSSCategory(SSCategoryDto ssCategoryDto) {
		
		try {
			ssCategoryRepo.deleteById(ssCategoryDto.getCategoryId());
			ssCategoryDto.setErrCode(200);
			ssCategoryDto.setErrSuccess("Success");
		} catch (Exception e) {
			ssCategoryDto.setErrCode(283);
			ssCategoryDto.setErrSuccess("Failure");
			e.printStackTrace();
		}
		return ssCategoryDto;
	}

	@Override
	public SSCategoryDto createSSCategory(SSCategoryDto ssCategoryDto) {
		try {
			ssCategoryRepo.save(entityDtoMapper.convertToEntity(ssCategoryDto));
			ssCategoryDto.setErrCode(200);
			ssCategoryDto.setErrSuccess("Success");
		} catch (ParseException e) {
			ssCategoryDto.setErrCode(283);
			ssCategoryDto.setErrSuccess("Failure");
			e.printStackTrace();
		}
		return ssCategoryDto;
	}

	@Override
	public SpendMoneyDto deleteSpendMoney(SpendMoneyDto spendMoneyDto) {
		try {
			spendMoneyRepo.deleteById(spendMoneyDto.getSpendMoneyId());
			spendMoneyDto.setErrCode(200);
			spendMoneyDto.setErrMessage("Success");
		} catch (Exception e) {
			spendMoneyDto.setErrCode(283);
			spendMoneyDto.setErrMessage("Failure");
		}
		return spendMoneyDto;
	}

	@Override
	public ReceiveMoneyDto deleteReceiveMoney(ReceiveMoneyDto receiveMoneyDto) {
		try {
			receiveMoneyRepo.deleteById(receiveMoneyDto.getReceiveMoneyId());
			receiveMoneyDto.setErrCode(200);
			receiveMoneyDto.setErrMessage("Success");
		} catch (Exception e) {
			receiveMoneyDto.setErrCode(283);
			receiveMoneyDto.setErrMessage("Failure");
		}
		return receiveMoneyDto;
	}

	@Override
	public List<SSPurchaseDto> listPurchaseNearingPayment(SSPurchaseDto SSPurchaseDto) {
		List<SSPurchaseDto> purchaseDtoList = new ArrayList<SSPurchaseDto>();
		Calendar cal = Calendar.getInstance();  
		Date startDate = Calendar.getInstance().getTime(); 
		cal.setTime(startDate);
		cal.add(Calendar.DAY_OF_MONTH, 5);  
		Date endDate = cal.getTime();
		java.sql.Date sqlDate1 = new java.sql.Date(startDate.getTime());
		java.sql.Date sqlDate2 = new java.sql.Date(endDate.getTime());
		for(SSPurchase purchase : ssPurchaseRepo.findByChequePaymentDateBetweenOrderByChequePaymentDateDesc(sqlDate1, sqlDate2)) {
			purchaseDtoList.add(entityDtoMapper.convertToDto(purchase));
		}
		return purchaseDtoList;
	}

	@Override
	public SSInvoiceDto deleteInvoice(SSInvoiceDto ssInvoiceDto) {
		try {
			ssInvoiceRepo.deleteById(ssInvoiceDto.getInvoiceId());
			ssItemDetailRepo.deleteByItemCategoryAndItemCategoryId(1, ssInvoiceDto.getInvoiceId());
			ssInvoiceDto.setErrCode(200);
			ssInvoiceDto.setErrMessage("Success");
		} catch (Exception e) {
			e.printStackTrace();
			ssInvoiceDto.setErrCode(210);
			ssInvoiceDto.setErrMessage("Something Went Wrong ...!");
		}
		return ssInvoiceDto;
	}

	@Override
	public SSTourDto createTour(SSTourDto ssTourDto) {
		try {
			ssTourRepo.save(entityDtoMapper.convertToEntity(ssTourDto));
			ssTourDto.setErrCode(200);
			ssTourDto.setErrMessage("Success");
		} catch (Exception e) {
			ssTourDto.setErrCode(283);
			ssTourDto.setErrMessage("Failure");
		}
		return ssTourDto;
	}

	@Override
	public List<SSTourDto> listTour(SSTourDto ssTourDto) {
		List<SSTourDto> listTour = new ArrayList<SSTourDto>();
		
		for(SSTour tour : ssTourRepo.findAll()) {
			listTour.add(entityDtoMapper.convertToDto(tour));
		}
		return listTour;
	}

	@Override
	public SSTourDto deleteTour(SSTourDto ssTourDto) {
		try {
			ssTourRepo.deleteById(ssTourDto.getSsTourId());
			ssTourDto.setErrCode(200);
			ssTourDto.setErrMessage("Success");
		} catch (Exception e) {
			ssTourDto.setErrCode(283);
			ssTourDto.setErrMessage("Failure");
		}
		return ssTourDto;
	}

	@Override
	public VehicleDto createVehicle(VehicleDto vehicleDto) {
		try {
			vehicleRepo.save(entityDtoMapper.convertToEntity(vehicleDto));
			vehicleDto.setErrCode(200);
			vehicleDto.setErrMessage("Success");
		} catch (Exception e) {
			vehicleDto.setErrCode(283);
			vehicleDto.setErrMessage("Failure");
		}
		return vehicleDto;
	}

	@Override
	public List<VehicleDto> listVehicle(VehicleDto vehicleDto) {
		List<VehicleDto> vehicleList = new ArrayList<VehicleDto>();
		
		for(Vehicle vehicle : vehicleRepo.findAll()) {
			vehicleList.add(entityDtoMapper.convertToDto(vehicle));
		}
		return vehicleList;
	}

	@Override
	public VehicleDto deleteVehicle(VehicleDto vehicleDto) {
		try {
			vehicleRepo.deleteById(vehicleDto.getVehicleId());
			vehicleDto.setErrCode(200);
			vehicleDto.setErrMessage("Success");
		} catch (Exception e) {
			vehicleDto.setErrCode(283);
			vehicleDto.setErrMessage("Failure");
		}
		return vehicleDto;
	}

	@Override
	public SSWorkCategoryDto deleteWorkCategory(SSWorkCategoryDto ssWorkCategoryDto) {
		try {
			ssWorkCategoryRepo.deleteById(ssWorkCategoryDto.getCategoryId());
			ssWorkCategoryDto.setErrCode(200);
			ssWorkCategoryDto.setErrMessage("Success");
		} catch (Exception e) {
			ssWorkCategoryDto.setErrCode(283);
			ssWorkCategoryDto.setErrMessage("Success");
		}
		
		return ssWorkCategoryDto;
	}

	@Override
	public SSContactDto createContact(SSContactDto ssContactDto) {
		try {
			SSContact ssContact = ssContactRepo.save(entityDtoMapper.convertToEntity(ssContactDto));
			
			for(ContactDetails contactDetails : ssContactDto.getContactDetails()) {
				contactDetails.setTypeId(ssContact.getSsContactId());
				contactDetailsRepo.save(contactDetails);
			}
			ssContactDto.setErrCode(200);
			ssContactDto.setErrMessage("Success");
		} catch (Exception e) {
			ssContactDto.setErrCode(283);
			ssContactDto.setErrMessage("Failure");
			e.printStackTrace();
		}
		return ssContactDto;
	}

	@Override
	public List<SSContactDto> listContact(SSContactDto ssContactDto) {
		List<SSContactDto> contactDtoList = new ArrayList<SSContactDto>();
		List<SSContact> contactList = new ArrayList<SSContact>();
		
		if(ssContactDto.isGetAll()) {
			contactList = (List<SSContact>) ssContactRepo.findAll();			
		}else {
			contactList = ssContactRepo.findByCategoryId(ssContactDto.getCategoryId());
		}
		
		for (SSContact contact : contactList){
			contactDtoList.add(entityDtoMapper.convertToDto(contact));
		}
		return contactDtoList;
	}

	@Override
	public SSContactDto deleteContact(SSContactDto ssContactDto) {
		try {
			ssContactRepo.deleteById(ssContactDto.getSsContactId());
			contactDetailsRepo.deleteByContactTypeAndTypeId(2, ssContactDto.getSsContactId());
			ssContactDto.setErrCode(200);
			ssContactDto.setErrMessage("Success");
		} catch (Exception e) {
			ssContactDto.setErrCode(283);
			ssContactDto.setErrMessage("Failure");
			e.printStackTrace();
		}
		return ssContactDto;
	}

	@Override
	public SSContactDto getContactDetails(SSContactDto ssContactDto) {
		SSContactDto contactDto = new SSContactDto();
		
		contactDto = entityDtoMapper.convertToDto(ssContactRepo.findById(ssContactDto.getSsContactId()).get());
		
		contactDto.setContactDetails(contactDetailsRepo.findByContactTypeAndTypeId(2, ssContactDto.getSsContactId()));
		return contactDto;
	}
	
	private void saveFileDetails(int category, int categoryId, List<SSFileStorage> fileList) {
		
		for(SSFileStorage file : fileList) {
			file.setCategoryType(category);
			file.setCategoryId(categoryId);
			ssFileStorageRepo.save(file);	
		}
		
	}

	@Override
	public CompanyEmployeeDto createCompanyEmployee(CompanyEmployeeDto companyEmployeeDto) {
		
		if(companyEmployeeDto.getCategoryId() == 0) {
			companyEmployeeDto.setErrCode(283);
			companyEmployeeDto.setErrMessage("Category ID not found");
			return companyEmployeeDto;
		}
		
		try {
			CompanyEmployee companyEmployee = companyEmployeeRepo.save(entityDtoMapper.convertToEntity(companyEmployeeDto));
			if(companyEmployeeDto.getFileList() == null) {
				
			}else {
				saveFileDetails(4, companyEmployee.getCompanyEmployeeId(), companyEmployeeDto.getFileList());
			}
			companyEmployeeDto.setErrCode(200);
			companyEmployeeDto.setErrMessage("Success");
		} catch (Exception e) {
			companyEmployeeDto.setErrCode(283);
			companyEmployeeDto.setErrMessage("Failure");
			e.printStackTrace();
		} 
		
		return companyEmployeeDto;
	}

	@Override
	public List<CompanyEmployeeDto> listCompanyEmployee(CompanyEmployeeDto companyEmployeeDto) {
		List<CompanyEmployeeDto> employeeDtoList = new ArrayList<CompanyEmployeeDto>();
		List<CompanyEmployee> employeeList ;
		
		if(companyEmployeeDto.isGetAll()) {
			employeeList = (List<CompanyEmployee>) companyEmployeeRepo.findAll();			
		}else {
			employeeList = companyEmployeeRepo.findByCategoryId(companyEmployeeDto.getCategoryId());
		}
		
		
		for(CompanyEmployee companyEmployee : employeeList) {
			employeeDtoList.add(entityDtoMapper.convertToDto(companyEmployee));
		}
		return employeeDtoList;
	}

	@Override
	public CompanyEmployeeDto deleteCompanyEmployee(CompanyEmployeeDto companyEmployeeDto) {
		
		try {
			companyEmployeeRepo.deleteById(companyEmployeeDto.getCompanyEmployeeId());
			companyEmployeeDto.setErrCode(200);
			companyEmployeeDto.setErrMessage("Success");
		} catch (Exception e) {
			companyEmployeeDto.setErrCode(283);
			companyEmployeeDto.setErrMessage("Failure");
		}
		return companyEmployeeDto;
	}

	@Override
	public CompanyEmployeeDto getCompanyEmployeeDetails(CompanyEmployeeDto companyEmployeeDto) {
		CompanyEmployeeDto employeeDto = new CompanyEmployeeDto();
		employeeDto = entityDtoMapper.convertToDto(companyEmployeeRepo.findById(companyEmployeeDto.getCompanyEmployeeId()).get());
		employeeDto.setFileList(ssFileStorageRepo.findByCategoryTypeAndCategoryId(4, companyEmployeeDto.getCompanyEmployeeId()));
		
		return employeeDto;
	}

	@Transactional
	@Override
	public SSInventoryDto createInventory(SSInventoryDto dto) {
	    try {
	        SSInventory inv = ssInventoryRepo.save(entityDtoMapper.convertToEntity(dto));

	        List<SSTicketList>  tickets = dto.getTicketList();
	        int total = tickets.size();
	        int available = (int) tickets.stream().filter(t -> !t.isUploaded()).count();

	        for (SSTicketList t : tickets) {
	            t.setSsInventoryId(inv.getSsInventoryId());
	        }

	        ssTicketListRepo.saveAll(tickets); // single call

	        inv.setAvailableTicket(available);
	        inv.setUploadedTotal(total);

	        dto.setErrorCode(200);
	        dto.setErrorMessage("Success");
	    } catch (Exception e) {
	        dto.setErrorCode(251);
	        dto.setErrorMessage("Failure");
	        e.printStackTrace();
	    }
	    return dto;
	}
	
//	@Override
//	public SSInventoryDto createInventory(SSInventoryDto ssInventoryDto) {
//		int available = 0;
//		int total = 0;
//		
//		try {
//			SSInventory ssInventory = ssInventoryRepo.save(entityDtoMapper.convertToEntity(ssInventoryDto));
//			
//			for(SSTicketList ticket : ssInventoryDto.getTicketList()) {
//				
//				total = total + 1;
//				
//				if(ticket.isUploaded()) {
//					
//				}else {
//					available = available + 1;
//				}
//				ticket.setSsInventoryId(ssInventory.getSsInventoryId());
//				ssTicketListRepo.save(ticket);
//			}
//			ssInventory.setAvailableTicket(available);
//			ssInventory.setUploadedTotal(total);
//			ssInventoryRepo.save(ssInventory);
//			ssInventoryDto.setErrorCode(200);
//			ssInventoryDto.setErrorMessage("Success");
//		} catch (ParseException e) {
//			ssInventoryDto.setErrorCode(251);
//			ssInventoryDto.setErrorMessage("Failure");
//			e.printStackTrace();
//		}
//		return ssInventoryDto;
//	}

	@Override
	public SSInventoryDto editInventory(SSInventoryDto ssInventoryDto) {
		return null;
	}
	
	public SSTourInvoiceDto createTourInvoice(SSTourInvoiceDto ssTourInvoiceDto) {
		
		try {
			StartingNumber startingInvoiceNumber = startingNumberRepo.findById(4).get();
			int lastInvoiceNumber = startingInvoiceNumber.getInvoiceNumber();
			lastInvoiceNumber = lastInvoiceNumber + 1;
			startingInvoiceNumber.setInvoiceNumber(lastInvoiceNumber);
			startingNumberRepo.save(startingInvoiceNumber);
			String invoiceNumber = "TPINV"+String.format("%05d", lastInvoiceNumber);
			ssTourInvoiceDto.setInvoiceNumber(invoiceNumber);
			SSTourInvoice ssTourInvoice = ssTourInvoiceRepo.save(entityDtoMapper.convertToEntity(ssTourInvoiceDto));
			
			for(SSTourInvoiceItem ssTourInvoiceItem : ssTourInvoiceDto.getItemList()) {
				ssTourInvoiceItem.setSsTourInvoiceId(ssTourInvoice.getSsTourInvoiceId());
				ssTourInvoiceItemRepo.save(ssTourInvoiceItem);
			}
			ssTourInvoiceDto.setErrorCode(200);
			ssTourInvoiceDto.setErrorMessage("Success");
		} catch (ParseException e) {
			ssTourInvoiceDto.setErrorCode(283);
			ssTourInvoiceDto.setErrorMessage("Failure");
			e.printStackTrace();
		} 
		return ssTourInvoiceDto;
	}

	@Override
	public List<SSTourInvoiceDto> listTourInvoice(SSTourInvoiceDto ssInvoiceDto) {
		List<SSTourInvoiceDto> tourInvoiceListDto = new ArrayList<SSTourInvoiceDto>();
		List<SSTourInvoice> tourInvoiceList = new ArrayList<SSTourInvoice>();
		
		if(ssInvoiceDto.isGetAll()) {
			tourInvoiceList = ssTourInvoiceRepo.findAllByOrderBySsTourInvoiceId();
		}else {
			tourInvoiceList = ssTourInvoiceRepo.findByCategoryIdOrderBySsTourInvoiceId(ssInvoiceDto.getCategoryId());
		}
		
		for(SSTourInvoice ssTourInvoice : tourInvoiceList) {
			tourInvoiceListDto.add(entityDtoMapper.convertToDto(ssTourInvoice));
		}
		return tourInvoiceListDto;
	}

	@Override
	public SSTourInvoiceDto editTourInvoice(SSTourInvoiceDto ssTourInvoiceDto) {
		try {
			
			SSTourInvoice ssTourInvoice = ssTourInvoiceRepo.save(entityDtoMapper.convertToEntity(ssTourInvoiceDto));
			
			for(SSTourInvoiceItem ssTourInvoiceItem : ssTourInvoiceDto.getItemList()) {
				ssTourInvoiceItem.setSsTourInvoiceId(ssTourInvoice.getSsTourInvoiceId());
				ssTourInvoiceItemRepo.save(ssTourInvoiceItem);
			}
			ssTourInvoiceDto.setErrorCode(200);
			ssTourInvoiceDto.setErrorMessage("Success");
		} catch (ParseException e) {
			ssTourInvoiceDto.setErrorCode(283);
			ssTourInvoiceDto.setErrorMessage("Failure");
			e.printStackTrace();
		} 
		return ssTourInvoiceDto;
	}

	@Override
	public List<SSInventoryDto> listInventory(SSInventoryDto ssInventoryDto) {
		List<SSInventoryDto> inventoryDtoList = new ArrayList<SSInventoryDto>();
		List<SSInventory> inventoryList =  new ArrayList<SSInventory>();
		if(ssInventoryDto.isGetAll()) {
			inventoryList = (List<SSInventory>) ssInventoryRepo.findAll();
		}else {
			inventoryList = ssInventoryRepo.findByCategoryId(ssInventoryDto.getCategoryId());
		}
		
		for(SSInventory inventory: inventoryList) {
			inventoryDtoList.add(entityDtoMapper.convertToDto(inventory));
		}
		return inventoryDtoList;
	}

	@Override
	public SSInventoryDto getInventoryDetail(SSInventoryDto ssInventoryDto) {
		
		ssInventoryDto = entityDtoMapper.convertToDto(ssInventoryRepo.findById(ssInventoryDto.getSsInventoryId()).get());
		ssInventoryDto.setTicketList(ssTicketListRepo.findBySsInventoryIdOrderByOrdinal(ssInventoryDto.getSsInventoryId()));
		
		return ssInventoryDto;
	}

	@Override
	public List<SSInventoryDto> searchTicket(SSInventoryDto ssInventoryDto) {
		List<SSTicketList> ticketList = new ArrayList<SSTicketList>();
		List<SSInventoryDto> inventoryList = new ArrayList<SSInventoryDto>();
		
		ticketList = ssTicketListRepo.findByTicketNumber(ssInventoryDto.getTicketNumber());
		
		for(SSTicketList ticket: ticketList) {
			try {
				SSInventoryDto invt = new SSInventoryDto();
				invt = entityDtoMapper.convertToDto(ssInventoryRepo.findById(ticket.getSsInventoryId()).get());
				inventoryList.add(invt);
			}catch (Exception e) {
				
			}
		}
		return inventoryList;
	}

	@Override
	public List<SSInventoryDto> searchSendTo(SSInventoryDto ssInventoryDto) {
		List<SSTicketList> ticketList = new ArrayList<SSTicketList>();
		List<SSInventoryDto> inventoryList = new ArrayList<SSInventoryDto>();
		
		ticketList = ssTicketListRepo.findBySendToIgnoreCaseContaining(ssInventoryDto.getSendTo());
		
		for(SSTicketList ticket: ticketList) {
			try {
				SSInventoryDto invt = new SSInventoryDto();
				invt = entityDtoMapper.convertToDto(ssInventoryRepo.findById(ticket.getSsInventoryId()).get());
				inventoryList.add(invt);
			}catch (Exception e) {
				
			}
		}
		return inventoryList;
	}
	
	@Override
	public SSInventoryDto deleteInventory(SSInventoryDto ssInventoryDto) {
		
		try {
			ssInventoryRepo.deleteById(ssInventoryDto.getSsInventoryId());
			ssTicketListRepo.deleteBySsInventoryId(ssInventoryDto.getSsInventoryId());
		}catch(Exception e) {
			ssInventoryDto.setErrorCode(251);
			ssInventoryDto.setErrorMessage("Error In deleting");
		}
		
		return ssInventoryDto;
	}
	
	public SSTourInvoiceDto deleteTourInvoice(SSTourInvoiceDto ssInvoiceDto) {
		
		try {
			ssTourInvoiceRepo.deleteById(ssInvoiceDto.getSsTourInvoiceId());
			for(SSTourInvoiceItem invoiceItem : ssTourInvoiceItemRepo.findBySsTourInvoiceIdOrderBySsTourInvoiceItemId(ssInvoiceDto.getSsTourInvoiceId())) {
				ssTourInvoiceItemRepo.deleteById(invoiceItem.getSsTourInvoiceItemId());
			}
			ssInvoiceDto.setErrorCode(200);
			ssInvoiceDto.setErrorMessage("Success");
		} catch (Exception e) {
			e.printStackTrace();
			ssInvoiceDto.setErrorCode(283);
			ssInvoiceDto.setErrorMessage("Failure");
		}
		
		return ssInvoiceDto;
	}

	@Override
	public SSTourInvoiceDto getTourInvoiceDetails(SSTourInvoiceDto ssInvoiceDto) {
		SSTourInvoiceDto ssInvoiceDtoRtn = entityDtoMapper.convertToDto(ssTourInvoiceRepo.findById(ssInvoiceDto.getSsTourInvoiceId()).get());
		List<SSTourInvoiceItem> itemList = ssTourInvoiceItemRepo.findBySsTourInvoiceIdOrderBySsTourInvoiceItemId(ssInvoiceDtoRtn.getSsTourInvoiceId());
		System.out.println(itemList.size());
		ssInvoiceDtoRtn.setItemList(itemList);
		
		return ssInvoiceDtoRtn;
	}

	@Override
	public SSDataEntryDto createDataEntry(SSDataEntryDto ssDataEntryDto) {
		
		try {
			ssDataEntryRepo.save(entityDtoMapper.convertToEntity(ssDataEntryDto));
			ssDataEntryDto.setErrorCode(200);
		} catch (ParseException e) {
			ssDataEntryDto.setErrorCode(283);
			e.printStackTrace();
		}
		return ssDataEntryDto;
	}

	@Override
	public SSDataEntryDto editDataEntry(SSDataEntryDto ssDataEntryDto) {
		try {
			ssDataEntryRepo.save(entityDtoMapper.convertToEntity(ssDataEntryDto));
			ssDataEntryDto.setErrorCode(200);
		} catch (ParseException e) {
			ssDataEntryDto.setErrorCode(283);
			e.printStackTrace();
		}
		return ssDataEntryDto;
	}

	@Override
	public SSDataEntryDto deleteDataEntry(SSDataEntryDto ssDataEntryDto) {
		
		try {
			ssDataEntryRepo.deleteById(ssDataEntryDto.getDataEntryId());
		} catch (Exception e) {
			ssDataEntryDto.setErrorCode(283);
			e.printStackTrace();
		}
		return ssDataEntryDto;
	}

	@Override
	public List<SSDataEntryDto> listDataEntry(SSDataEntryDto ssDataEntryDto) {
		List<SSDataEntryDto> dataEntryDtoList = new ArrayList<SSDataEntryDto>();
		List<SSDataEntry> dataEntryList = new ArrayList<SSDataEntry>();
		
		if(ssDataEntryDto.isGetAll()) {
			dataEntryList = (List<SSDataEntry>) ssDataEntryRepo.findAll();
		}else {
			dataEntryList = ssDataEntryRepo.findBycategoryId(ssDataEntryDto.getCategoryId());
		}
		for(SSDataEntry dataEntry : dataEntryList) {
			dataEntryDtoList.add(entityDtoMapper.convertToDto(dataEntry));
		}
		return dataEntryDtoList;
	}

	@Override
	public SSInventoryDto generateTicketBarcode(SSInventoryDto ssInventoryDto) {
		String generatedString = new String();
		List<String> ticketList = new ArrayList<String>();
		
		for(int i = 0; i < ssInventoryDto.getNofTickets(); i++) {
			
			if(ssInventoryDto.isAlphaNumeric()) {
				generatedString = RandomStringUtils.randomAlphanumeric(ssInventoryDto.getLength());	
			}else {
				generatedString = RandomStringUtils.randomNumeric(ssInventoryDto.getLength());
			}
			
			generatedString = generatedString.toUpperCase();
			
			ticketList.add(generatedString);
		}
		ssInventoryDto.setTicketNumberList(checkForDuplicate(ticketList, ssInventoryDto.getCategoryId(), ssInventoryDto.isAlphaNumeric(), ssInventoryDto.getLength()));
		
		return ssInventoryDto;
	}
	
	private List<String> checkForDuplicate(List<String> ticketList, int categoryId, boolean alphaNumeric, int length){
		
		List<SSInventory> inventoryList = new ArrayList<SSInventory>();
		List<Integer> idList = new ArrayList<Integer>();
		
		inventoryList = ssInventoryRepo.findByCategoryId(categoryId);
		
		if(inventoryList.size() > 0) {
			for(SSInventory inventory : inventoryList) {
				idList.add(inventory.getSsInventoryId());
			}
			
			List<SSTicketList> duplicateTickets = new ArrayList<SSTicketList>();
			
			duplicateTickets = ssTicketListRepo.findByTicketNumberInAndSsInventoryIdIn(ticketList, idList);
			
			if(duplicateTickets.size() > 0) {
				for(int i = 0 ; i < duplicateTickets.size() ; i++) {
					
					SSTicketList ticket = duplicateTickets.get(i);
					System.out.println(ticket.getTicketNumber());
					ticketList.remove(ticket.getTicketNumber());
					String generatedString = new String();
					if(alphaNumeric) {
						generatedString = RandomStringUtils.randomAlphanumeric(length);	
					}else {
						generatedString = RandomStringUtils.randomNumeric(length);
					}
					ticketList.add(generatedString);
				}
				
				return checkForDuplicate(ticketList, categoryId, alphaNumeric, length);
			}else {
				return ticketList;
			}
		}else {
			return ticketList;
		}
	}

	@Override
	public EmailDto sendBulkEmail(EmailDto emailDto) {
//	    final String username = emailDto.getUserName();
//	    final String password = emailDto.getPassword();
//	    Properties props = new Properties();
//	    props.put("mail.smtp.auth", "true");
//	    props.put("mail.smtp.ssl.enable", "true");
//	    props.put("mail.smtp.host", emailDto.getHost());
//	    props.put("mail.smtp.port", emailDto.getPort());
//
//	    Session session = Session.getInstance(props,
//	            new javax.mail.Authenticator() {
//	        protected PasswordAuthentication getPasswordAuthentication() {
//	            return new PasswordAuthentication(username, password);
//	        }
//	    });
//
//	    try {
//
//	        Message message = new MimeMessage(session);
//	        message.setFrom(new InternetAddress(emailDto.getUserName()));
//	        
//	        for(String mailId : emailDto.getEmailTo()) {
//	        	 message.addRecipients(Message.RecipientType.TO,
//	 	                InternetAddress.parse(mailId));
//	        	 System.out.println(mailId);
//	        }
//
//	        for(String mailId : emailDto.getEmailCc()) {
//	        	 message.addRecipients(Message.RecipientType.CC,
//	 	                InternetAddress.parse(mailId));
//	        	 System.out.println(mailId);
//	        }
//	        
//	        for(String mailId : emailDto.getEmailBcc()) {
//	        	 message.addRecipients(Message.RecipientType.BCC,
//	 	                InternetAddress.parse(mailId));
//	        	 System.out.println(mailId);
//	        }
////	        message.addRecipients(null, null);
//	        message.setSubject(emailDto.getSubject());
//	        message.setContent(emailDto.getBody(), "text/html; charset=utf-8");
//	        System.out.println("Send mail");
//	        Transport.send(message);
//	        System.out.println("Done");
//	        emailDto.setErrorCode(200);
//	        emailDto.setPassword("");
//	        emailDto.setUserName("");
//	    } catch (MessagingException e) {
//	    	emailDto.setErrorCode(263);
//	    	emailDto.setErrorMessage(e.getMessage());
//	    	e.printStackTrace();
//	        throw new RuntimeException(e);
//	    }

		return emailDto;
	}

	@Override
	public DailyEntryDto createDailyEntry(DailyEntryDto dailyEntryDto) {
		
		try {
			dailyEntryRepo.save(entityDtoMapper.convertToEntity(dailyEntryDto));
			
			try {
				CompanyName name = new CompanyName();
				
				name.setName(dailyEntryDto.getCompanyName());
				companyNameRepo.save(name);
			} catch (Exception e) {
				
			}
			dailyEntryDto.setErrorCode(200);
		} catch (Exception e) {
			dailyEntryDto.setErrorCode(263);
		}
		return dailyEntryDto;
	}

	@Override
	public DailyEntryDto getDailyEntry(DailyEntryDto dailyEntryDto) {
		
		try {
			DailyEntry dailyEntry = new DailyEntry();
			
			dailyEntry = dailyEntryRepo.findById(dailyEntryDto.getDailyEntryId()).get();
			
			dailyEntryDto = entityDtoMapper.convertToDto(dailyEntry);
			dailyEntryDto.setErrorCode(200);
		} catch (Exception e) {
			dailyEntryDto.setErrorCode(261);
		}
		return dailyEntryDto;
	}

	@Override
	public List<DailyEntryDto> getDailyEntryList(DailyEntryDto dailyEntryDto) {
		List<DailyEntryDto> dailyEntryDtoList = new ArrayList<DailyEntryDto>();
		List<DailyEntry> dailyEntryList = new ArrayList<DailyEntry>();
		
		if(dailyEntryDto.isGetAll()) {
			dailyEntryList = dailyEntryRepo.findAllByOrderByEntryDateDesc();
		}else {
			dailyEntryList = dailyEntryRepo.findByCategoryIdOrderByEntryDateDesc(dailyEntryDto.getCategoryId());
		}
		
		for(DailyEntry dailyEntry : dailyEntryList) {
			DailyEntryDto dailyEntryRtnDto = new DailyEntryDto();
			
			dailyEntryRtnDto = entityDtoMapper.convertToDto(dailyEntry);
			dailyEntryDtoList.add(dailyEntryRtnDto);
		}
		return dailyEntryDtoList;
	}

	@Override
	public List<CompanyName> getCompanyNameList() {
		return (List<CompanyName>) companyNameRepo.findAll();
	}


}
