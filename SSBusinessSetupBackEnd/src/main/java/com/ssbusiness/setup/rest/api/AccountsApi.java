package com.ssbusiness.setup.rest.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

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

@RequestMapping("/accounts")
public interface AccountsApi {

	@PostMapping(value = "/createInvoice", produces = { "application/json" }, consumes = { "application/json" })
	SSInvoiceDto createInvoice(@RequestBody SSInvoiceDto ssInvoiceDto) throws Exception;

	@PostMapping(value = "/listInvoice", produces = { "application/json" }, consumes = { "application/json" })
	List<SSInvoiceDto> listInvoice(@RequestBody SSInvoiceDto ssInvoiceDto) throws Exception;

	@PostMapping(value = "/editInvoice", produces = { "application/json" }, consumes = { "application/json" })
	SSInvoiceDto editInvoice(@RequestBody SSInvoiceDto ssInvoiceDto) throws Exception;

	@PostMapping(value = "/deleteInvoice", produces = { "application/json" }, consumes = { "application/json" })
	SSInvoiceDto deleteInvoice(@RequestBody SSInvoiceDto ssInvoiceDto) throws Exception;

	@PostMapping(value = "/createSpendMoney", produces = { "application/json" }, consumes = { "application/json" })
	SpendMoneyDto createSpendMoney(@RequestBody SpendMoneyDto spendMoneyDto) throws Exception;

	@PostMapping(value = "/listSpendMoney", produces = { "application/json" }, consumes = { "application/json" })
	List<SpendMoneyDto> listSpendMoney(@RequestBody SpendMoneyDto spendMoneyDto) throws Exception;

	@PostMapping(value = "/editSpendMoney", produces = { "application/json" }, consumes = { "application/json" })
	SpendMoneyDto editSpendMoney(@RequestBody SpendMoneyDto spendMoneyDto) throws Exception;

	@PostMapping(value = "/deleteSpendMoney", produces = { "application/json" }, consumes = { "application/json" })
	SpendMoneyDto deleteSpendMoney(@RequestBody SpendMoneyDto spendMoneyDto) throws Exception;

	@PostMapping(value = "/createReceiveMoney", produces = { "application/json" }, consumes = { "application/json" })
	ReceiveMoneyDto createReceiveMoney(@RequestBody ReceiveMoneyDto receiveMoneyDto) throws Exception;

	@PostMapping(value = "/deleteReceiveMoney", produces = { "application/json" }, consumes = { "application/json" })
	ReceiveMoneyDto deleteReceiveMoney(@RequestBody ReceiveMoneyDto receiveMoneyDto) throws Exception;

	@PostMapping(value = "/listReceiveMoney", produces = { "application/json" }, consumes = { "application/json" })
	List<ReceiveMoneyDto> listReceiveMoney(@RequestBody ReceiveMoneyDto receiveMoneyDto) throws Exception;

	@PostMapping(value = "/editReceiveMoney", produces = { "application/json" }, consumes = { "application/json" })
	ReceiveMoneyDto editReceiveMoney(@RequestBody ReceiveMoneyDto receiveMoneyDto) throws Exception;

	@PostMapping(value = "/getReceiveMoney", produces = { "application/json" }, consumes = { "application/json" })
	ReceiveMoneyDto getReceiveMoney(@RequestBody ReceiveMoneyDto receiveMoneyDto) throws Exception;

	@PostMapping(value = "/getSpendMoney", produces = { "application/json" }, consumes = { "application/json" })
	SpendMoneyDto getSpendMoney(@RequestBody SpendMoneyDto spendMoneyDto) throws Exception;

	@PostMapping(value = "/getInvoice", produces = { "application/json" }, consumes = { "application/json" })
	SSInvoiceDto getInvoice(@RequestBody SSInvoiceDto ssInvoiceDto) throws Exception;

	@PostMapping(value = "/createDailyWork", produces = { "application/json" }, consumes = { "application/json" })
	DailyWorkDto createDailyWork(@RequestBody DailyWorkDto dailyWorkDto) throws Exception;

	@PostMapping(value = "/listDailyWork", produces = { "application/json" }, consumes = { "application/json" })
	List<DailyWorkDto> listDailyWork(@RequestBody DailyWorkDto dailyWorkDto) throws Exception;

	@PostMapping(value = "/editDailyWork", produces = { "application/json" }, consumes = { "application/json" })
	DailyWorkDto editDailyWork(@RequestBody DailyWorkDto dailyWorkDto) throws Exception;
	
	@PostMapping(value = "/getDailyWorkDetails", produces = { "application/json" }, consumes = { "application/json" })
	DailyWorkDto getDailyWorkDetails(@RequestBody DailyWorkDto dailyWorkDto) throws Exception;

	@PostMapping(value = "/listDailyWorkForAdmin", produces = { "application/json" }, consumes = { "application/json" })
	List<DailyWorkDto> listDailyWorkForAdmin(@RequestBody DailyWorkDto dailyWorkDto) throws Exception;

	@PostMapping(value = "/listExpiringDocuments", produces = { "application/json" }, consumes = { "application/json" })
	List<ExpiringDocumentDto> listExpiringDocuments(@RequestBody ExpiringDocumentDto expiringDocumentDto) throws Exception;

	@PostMapping(value = "/createWorkCategory", produces = { "application/json" }, consumes = { "application/json" })
	SSWorkCategoryDto createWorkCategory(@RequestBody SSWorkCategoryDto ssWorkCategoryDto) throws Exception;

	@PostMapping(value = "/deleteWorkCategory", produces = { "application/json" }, consumes = { "application/json" })
	SSWorkCategoryDto deleteWorkCategory(@RequestBody SSWorkCategoryDto ssWorkCategoryDto) throws Exception;

	@PostMapping(value = "/listWorkCategory", produces = { "application/json" }, consumes = { "application/json" })
	List<SSWorkCategoryDto> listWorkCategory(@RequestBody SSWorkCategoryDto ssWorkCategoryDto) throws Exception;

	@PostMapping(value = "/reCalculateTotalBalance", produces = { "application/json" }, consumes = { "application/json" })
	DailyWorkDto reCalculateTotalBalance(@RequestBody DailyWorkDto dailyWorkDto) throws Exception;

	@PostMapping(value = "/createPurchase", produces = { "application/json" }, consumes = { "application/json" })
	SSPurchaseDto createPurchase(@RequestBody SSPurchaseDto ssPurchaseDto) throws Exception;

	@PostMapping(value = "/listPurchase", produces = { "application/json" }, consumes = { "application/json" })
	List<SSPurchaseDto> listPurchase(@RequestBody SSPurchaseDto ssPurchaseDto) throws Exception;

	@PostMapping(value = "/deletePurchase", produces = { "application/json" }, consumes = { "application/json" })
	SSPurchaseDto deletePurchase(@RequestBody SSPurchaseDto ssPurchaseDto) throws Exception;
	
	@PostMapping(value = "/createPurchaseCategory", produces = { "application/json" }, consumes = { "application/json" })
	SSPurchaseDto createPurchaseCategory(@RequestBody SSPurchaseDto SSPurchaseDto) throws Exception;

	@PostMapping(value = "/listPurchaseCategory", produces = { "application/json" }, consumes = { "application/json" })
	List<SSPurchaseDto> listPurchaseCategory(@RequestBody SSPurchaseDto SSPurchaseDto) throws Exception;

	@PostMapping(value = "/listPurchaseNearingPayment", produces = { "application/json" }, consumes = { "application/json" })
	List<SSPurchaseDto> listPurchaseNearingPayment(@RequestBody SSPurchaseDto SSPurchaseDto) throws Exception;

	@PostMapping(value = "/deletePurchaseCategory", produces = { "application/json" }, consumes = { "application/json" })
	SSPurchaseDto deletePurchaseCategory(@RequestBody SSPurchaseDto SSPurchaseDto) throws Exception;
	
	@PostMapping(value = "/listSSCategory", produces = { "application/json" }, consumes = { "application/json" })
	List<SSCategoryDto> listSSCategory(@RequestBody SSCategoryDto ssCategoryDto) throws Exception;

	@PostMapping(value = "/deleteSSCategory", produces = { "application/json" }, consumes = { "application/json" })
	SSCategoryDto deleteSSCategory(@RequestBody SSCategoryDto ssCategoryDto) throws Exception;
	
	@PostMapping(value = "/createSSCategory", produces = { "application/json" }, consumes = { "application/json" })
	SSCategoryDto createSSCategory(@RequestBody SSCategoryDto ssCategoryDto) throws Exception;

	@PostMapping(value = "/createTour", produces = { "application/json" }, consumes = { "application/json" })
	SSTourDto createTour(@RequestBody SSTourDto ssTourDto) throws Exception;
	
	@PostMapping(value = "/listTour", produces = { "application/json" }, consumes = { "application/json" })
	List<SSTourDto> listTour(@RequestBody SSTourDto ssTourDto) throws Exception;

	@PostMapping(value = "/deleteTour", produces = { "application/json" }, consumes = { "application/json" })
	SSTourDto deleteTour(@RequestBody SSTourDto ssTourDto) throws Exception;

	@PostMapping(value = "/createVehicle", produces = { "application/json" }, consumes = { "application/json" })
	VehicleDto createVehicle(@RequestBody VehicleDto vehicleDto) throws Exception;
	
	@PostMapping(value = "/listVehicle", produces = { "application/json" }, consumes = { "application/json" })
	List<VehicleDto> listVehicle(@RequestBody VehicleDto vehicleDto) throws Exception;

	@PostMapping(value = "/deleteVehicle", produces = { "application/json" }, consumes = { "application/json" })
	VehicleDto deleteVehicle(@RequestBody VehicleDto vehicleDto) throws Exception;

	@PostMapping(value = "/createContact", produces = { "application/json" }, consumes = { "application/json" })
	SSContactDto createContact(@RequestBody SSContactDto ssContactDto) throws Exception;
	
	@PostMapping(value = "/listContact", produces = { "application/json" }, consumes = { "application/json" })
	List<SSContactDto> listContact(@RequestBody SSContactDto ssContactDto) throws Exception;

	@PostMapping(value = "/deleteContact", produces = { "application/json" }, consumes = { "application/json" })
	SSContactDto deleteContact(@RequestBody SSContactDto ssContactDto) throws Exception;

	@PostMapping(value = "/getContactDetails", produces = { "application/json" }, consumes = { "application/json" })
	SSContactDto getContactDetails(@RequestBody SSContactDto ssContactDto) throws Exception;

	@PostMapping(value = "/createCompanyEmployee", produces = { "application/json" }, consumes = { "application/json" })
	CompanyEmployeeDto createCompanyEmployee(@RequestBody CompanyEmployeeDto companyEmployeeDto) throws Exception;
	
	@PostMapping(value = "/listCompanyEmployee", produces = { "application/json" }, consumes = { "application/json" })
	List<CompanyEmployeeDto> listCompanyEmployee(@RequestBody CompanyEmployeeDto companyEmployeeDto) throws Exception;

	@PostMapping(value = "/deleteCompanyEmployee", produces = { "application/json" }, consumes = { "application/json" })
	CompanyEmployeeDto deleteCompanyEmployee(@RequestBody CompanyEmployeeDto companyEmployeeDto) throws Exception;

	@PostMapping(value = "/getCompanyEmployeeDetails", produces = { "application/json" }, consumes = { "application/json" })
	CompanyEmployeeDto getCompanyEmployeeDetails(@RequestBody CompanyEmployeeDto companyEmployeeDto) throws Exception;
	
	@PostMapping(value = "/createInventory", produces = { "application/json" }, consumes = { "application/json" })
	SSInventoryDto createInventory(@RequestBody SSInventoryDto ssInventoryDto) throws Exception;
	
	@PostMapping(value = "/editInventory", produces = { "application/json" }, consumes = { "application/json" })
	SSInventoryDto editInventory(@RequestBody SSInventoryDto ssInventoryDto) throws Exception;
	
	@PostMapping(value = "/listInventory", produces = { "application/json" }, consumes = { "application/json" })
	List<SSInventoryDto> listInventory(@RequestBody SSInventoryDto ssInventoryDto) throws Exception;

	@PostMapping(value = "/getInventoryDetail", produces = { "application/json" }, consumes = { "application/json" })
	SSInventoryDto getInventoryDetail(@RequestBody SSInventoryDto ssInventoryDto) throws Exception;

	@PostMapping(value = "/searchTicket", produces = { "application/json" }, consumes = { "application/json" })
	List<SSInventoryDto> searchTicket(@RequestBody SSInventoryDto ssInventoryDto) throws Exception;

	@PostMapping(value = "/searchSendTo", produces = { "application/json" }, consumes = { "application/json" })
	List<SSInventoryDto> searchSendTo(@RequestBody SSInventoryDto ssInventoryDto) throws Exception;

	@PostMapping(value = "/deleteInventory", produces = { "application/json" }, consumes = { "application/json" })
	SSInventoryDto deleteInventory(@RequestBody SSInventoryDto ssInventoryDto) throws Exception;

	@PostMapping(value = "/generateTicketBarcode", produces = { "application/json" }, consumes = { "application/json" })
	SSInventoryDto generateTicketBarcode(@RequestBody SSInventoryDto ssInventoryDto) throws Exception;

	@PostMapping(value = "/createTourInvoice", produces = { "application/json" }, consumes = { "application/json" })
	SSTourInvoiceDto createTourInvoice(@RequestBody SSTourInvoiceDto ssTourInvoiceDto) throws Exception;

	@PostMapping(value = "/listTourInvoice", produces = { "application/json" }, consumes = { "application/json" })
	List<SSTourInvoiceDto> listTourInvoice(@RequestBody SSTourInvoiceDto ssInvoiceDto) throws Exception;

	@PostMapping(value = "/editTourInvoice", produces = { "application/json" }, consumes = { "application/json" })
	SSTourInvoiceDto editTourInvoice(@RequestBody SSTourInvoiceDto ssInvoiceDto) throws Exception;

	@PostMapping(value = "/deleteTourInvoice", produces = { "application/json" }, consumes = { "application/json" })
	SSTourInvoiceDto deleteTourInvoice(@RequestBody SSTourInvoiceDto ssInvoiceDto) throws Exception;
	
	@PostMapping(value = "/getTourInvoiceDetails", produces = { "application/json" }, consumes = { "application/json" })
	SSTourInvoiceDto getTourInvoiceDetails(@RequestBody SSTourInvoiceDto ssInvoiceDto) throws Exception;
	
	@PostMapping(value = "/createDataEntry", produces = { "application/json" }, consumes = { "application/json" })
	SSDataEntryDto createDataEntry(@RequestBody SSDataEntryDto ssDataEntryDto) throws Exception;
	
	@PostMapping(value = "/editDataEntry", produces = { "application/json" }, consumes = { "application/json" })
	SSDataEntryDto editDataEntry(@RequestBody SSDataEntryDto ssDataEntryDto) throws Exception;
	
	@PostMapping(value = "/deleteDataEntry", produces = { "application/json" }, consumes = { "application/json" })
	SSDataEntryDto deleteDataEntry(@RequestBody SSDataEntryDto ssDataEntryDto) throws Exception;
	
	@PostMapping(value = "/listDataEntry", produces = { "application/json" }, consumes = { "application/json" })
	List<SSDataEntryDto> listDataEntry(@RequestBody SSDataEntryDto ssDataEntryDto) throws Exception;
	
	@PostMapping(value = "/sendBulkEmail", produces = { "application/json" }, consumes = { "application/json" })
	EmailDto sendBulkEmail(@RequestBody EmailDto emailDto) throws Exception;
	
	@PostMapping(value = "/createDailyEntry", produces = { "application/json" }, consumes = { "application/json" })
	DailyEntryDto createDailyEntry(@RequestBody DailyEntryDto dailyEntryDto) throws Exception;
	
	@PostMapping(value = "/getDailyEntry", produces = { "application/json" }, consumes = { "application/json" })
	DailyEntryDto getDailyEntry(@RequestBody DailyEntryDto dailyEntryDto) throws Exception;
	
	@PostMapping(value = "/getDailyEntryList", produces = { "application/json" }, consumes = { "application/json" })
	List<DailyEntryDto> getDailyEntryList(@RequestBody DailyEntryDto dailyEntryDto) throws Exception;
	
	@GetMapping(value = "/getCompanyNameList", produces = { "application/json" })
	List<CompanyName> getCompanyNameList() throws Exception;
}
