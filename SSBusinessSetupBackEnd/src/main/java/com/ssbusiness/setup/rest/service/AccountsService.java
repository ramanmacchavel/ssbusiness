package com.ssbusiness.setup.rest.service;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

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
import com.ssbusiness.setup.entity.CompanyName;

public interface AccountsService {

	public SSInvoiceDto createInvoice(SSInvoiceDto ssInvoiceDto) throws Exception ;
	
	public List<SSInvoiceDto> listInvoice(SSInvoiceDto ssInvoiceDto) throws Exception ;
	
	public SSInvoiceDto editInvoice(SSInvoiceDto ssInvoiceDto) throws Exception ;
	
	public SpendMoneyDto createSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception ;
	
	public List<SpendMoneyDto> listSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception ;
	
	public SpendMoneyDto editSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception ;
	
	public ReceiveMoneyDto createReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception ;
	
	public List<ReceiveMoneyDto> listReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception ;
	
	public ReceiveMoneyDto editReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception ;
	
	public ReceiveMoneyDto getReceiveMoney(@RequestBody ReceiveMoneyDto receiveMoneyDto) throws Exception;

	public SpendMoneyDto getSpendMoney(@RequestBody SpendMoneyDto spendMoneyDto) throws Exception;

	public SSInvoiceDto getInvoice(@RequestBody SSInvoiceDto ssInvoiceDto) throws Exception;
	
	public DailyWorkDto createDailyWork(DailyWorkDto dailyWorkDto) throws Exception ;

	public List<DailyWorkDto> listDailyWork(DailyWorkDto dailyWorkDto) throws Exception ;

	public DailyWorkDto editDailyWork(DailyWorkDto dailyWorkDto) throws Exception ;

	public DailyWorkDto getDailyWorkDetails(DailyWorkDto dailyWorkDto) throws Exception ;

	public List<DailyWorkDto> listDailyWorkForAdmin(DailyWorkDto dailyWorkDto) throws Exception;
	
	public List<ExpiringDocumentDto> listExpiringDocuments(ExpiringDocumentDto expiringDocumentDto);
	
	public SSWorkCategoryDto createWorkCategory(SSWorkCategoryDto ssWorkCategoryDto) throws Exception;
		
	public List<SSWorkCategoryDto> listWorkCategory(SSWorkCategoryDto ssWorkCategoryDto) throws Exception;
	
	public DailyWorkDto reCalculateTotalBalance(DailyWorkDto dailyWorkDto);

	public SSPurchaseDto createPurchase(SSPurchaseDto ssPurchaseDto);
	
	public List<SSPurchaseDto> listPurchase(SSPurchaseDto ssPurchaseDto);
	
	public SSPurchaseDto deletePurchase(SSPurchaseDto ssPurchaseDto);
	
	public SSPurchaseDto createPurchaseCategory(SSPurchaseDto SSPurchaseDto);
	
	public List<SSPurchaseDto> listPurchaseCategory(SSPurchaseDto SSPurchaseDto);
	
	public SSPurchaseDto deletePurchaseCategory(SSPurchaseDto SSPurchaseDto);
	
	public List<SSCategoryDto> listSSCategory(SSCategoryDto ssCategoryDto);
	
	public SSCategoryDto deleteSSCategory(SSCategoryDto ssCategoryDto);
	
	public SSCategoryDto createSSCategory(SSCategoryDto ssCategoryDto);
	
	public SpendMoneyDto deleteSpendMoney(SpendMoneyDto spendMoneyDto);
	
	public ReceiveMoneyDto deleteReceiveMoney(ReceiveMoneyDto receiveMoneyDto);
	
	public List<SSPurchaseDto> listPurchaseNearingPayment(SSPurchaseDto SSPurchaseDto);
	
	public SSInvoiceDto deleteInvoice(SSInvoiceDto ssInvoiceDto);
	
	public SSTourDto createTour(SSTourDto ssTourDto);
	
	public List<SSTourDto> listTour(SSTourDto ssTourDto);
	
	public SSTourDto deleteTour(SSTourDto ssTourDto);
	
	public VehicleDto createVehicle(VehicleDto vehicleDto);
	
	public List<VehicleDto> listVehicle(VehicleDto vehicleDto);
	
	public VehicleDto deleteVehicle(VehicleDto vehicleDto);
	
	public SSWorkCategoryDto deleteWorkCategory(SSWorkCategoryDto ssWorkCategoryDto);
	
	public SSContactDto createContact(SSContactDto ssContactDto);
	
	public List<SSContactDto> listContact(SSContactDto ssContactDto);
	
	public SSContactDto deleteContact(SSContactDto ssContactDto);
	
	public SSContactDto getContactDetails(SSContactDto ssContactDto);

	public CompanyEmployeeDto createCompanyEmployee(CompanyEmployeeDto companyEmployeeDto);
	
	public List<CompanyEmployeeDto> listCompanyEmployee(CompanyEmployeeDto companyEmployeeDto);
	
	public CompanyEmployeeDto deleteCompanyEmployee(CompanyEmployeeDto companyEmployeeDto);
	
	public CompanyEmployeeDto getCompanyEmployeeDetails(CompanyEmployeeDto companyEmployeeDto);
	
	public SSInventoryDto createInventory(SSInventoryDto ssInventoryDto);
	
	public SSInventoryDto editInventory(SSInventoryDto ssInventoryDto);
	
	public List<SSInventoryDto> listInventory(SSInventoryDto ssInventoryDto);
	
	public SSInventoryDto getInventoryDetail(SSInventoryDto ssInventoryDto);
	
	public List<SSInventoryDto> searchTicket(SSInventoryDto ssInventoryDto);
	
	public SSInventoryDto deleteInventory(SSInventoryDto ssInventoryDto);

	public SSTourInvoiceDto createTourInvoice(SSTourInvoiceDto ssTourInvoiceDto);
	
	public List<SSTourInvoiceDto> listTourInvoice(SSTourInvoiceDto ssInvoiceDto);
	
	public SSTourInvoiceDto editTourInvoice(SSTourInvoiceDto ssInvoiceDto);
	
	public SSTourInvoiceDto deleteTourInvoice(SSTourInvoiceDto ssInvoiceDto);
	
	public SSTourInvoiceDto getTourInvoiceDetails(SSTourInvoiceDto ssInvoiceDto);
	
	public SSDataEntryDto createDataEntry(SSDataEntryDto ssDataEntryDto);
	
	public SSDataEntryDto editDataEntry(SSDataEntryDto ssDataEntryDto);
	
	public SSDataEntryDto deleteDataEntry(SSDataEntryDto ssDataEntryDto);
	
	public List<SSDataEntryDto> listDataEntry(SSDataEntryDto ssDataEntryDto);
	
	public SSInventoryDto generateTicketBarcode(SSInventoryDto ssInventoryDto);
	
	public EmailDto sendBulkEmail(EmailDto emailDto);
	
	public List<SSInventoryDto> searchSendTo(SSInventoryDto ssInventoryDto);
	
	public DailyEntryDto createDailyEntry(DailyEntryDto dailyEntryDto);
	
	public DailyEntryDto getDailyEntry(DailyEntryDto dailyEntryDto);

	public List<DailyEntryDto> getDailyEntryList(DailyEntryDto dailyEntryDto);
	
	public List<CompanyName> getCompanyNameList();
}
