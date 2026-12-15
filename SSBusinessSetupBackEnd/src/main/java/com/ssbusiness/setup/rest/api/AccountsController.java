package com.ssbusiness.setup.rest.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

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
import com.ssbusiness.setup.rest.service.AccountsService;
import com.ssbusiness.setup.rest.service.ServiceProvider;

@RestController
public class AccountsController implements AccountsApi{

    @Autowired
    private ServiceProvider serviceProvider;    
    
	@Override
	public SSInvoiceDto createInvoice(SSInvoiceDto ssInvoiceDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createInvoice(ssInvoiceDto);
	}

	@Override
	public List<SSInvoiceDto> listInvoice(SSInvoiceDto ssInvoiceDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listInvoice(ssInvoiceDto);
	}

	@Override
	public SSInvoiceDto editInvoice(SSInvoiceDto ssInvoiceDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.editInvoice(ssInvoiceDto);
	}

	@Override
	public SpendMoneyDto createSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createSpendMoney(spendMoneyDto);
	}

	@Override
	public List<SpendMoneyDto> listSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listSpendMoney(spendMoneyDto);
	}

	@Override
	public SpendMoneyDto editSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.editSpendMoney(spendMoneyDto);
	}

	@Override
	public ReceiveMoneyDto createReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createReceiveMoney(receiveMoneyDto);
	}

	@Override
	public List<ReceiveMoneyDto> listReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listReceiveMoney(receiveMoneyDto);
	}

	@Override
	public ReceiveMoneyDto editReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.editReceiveMoney(receiveMoneyDto);
	}

	@Override
	public ReceiveMoneyDto getReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getReceiveMoney(receiveMoneyDto);
	}

	@Override
	public SpendMoneyDto getSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getSpendMoney(spendMoneyDto);
	}

	@Override
	public SSInvoiceDto getInvoice(SSInvoiceDto ssInvoiceDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getInvoice(ssInvoiceDto);
	}

	@Override
	public DailyWorkDto createDailyWork(DailyWorkDto dailyWorkDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createDailyWork(dailyWorkDto);
	}

	@Override
	public List<DailyWorkDto> listDailyWork(DailyWorkDto dailyWorkDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listDailyWork(dailyWorkDto);
	}

	@Override
	public DailyWorkDto editDailyWork(DailyWorkDto dailyWorkDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.editDailyWork(dailyWorkDto);
	}

	@Override
	public DailyWorkDto getDailyWorkDetails(DailyWorkDto dailyWorkDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getDailyWorkDetails(dailyWorkDto);
	}

	@Override
	public List<DailyWorkDto> listDailyWorkForAdmin(DailyWorkDto dailyWorkDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listDailyWorkForAdmin(dailyWorkDto);
	}

	@Override
	public List<ExpiringDocumentDto> listExpiringDocuments(ExpiringDocumentDto expiringDocumentDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listExpiringDocuments(expiringDocumentDto);
	}

	@Override
	public SSWorkCategoryDto createWorkCategory(SSWorkCategoryDto ssWorkCategoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createWorkCategory(ssWorkCategoryDto);
	}

	@Override
	public List<SSWorkCategoryDto> listWorkCategory(SSWorkCategoryDto ssWorkCategoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listWorkCategory(ssWorkCategoryDto);
	}

	@Override
	public DailyWorkDto reCalculateTotalBalance(DailyWorkDto dailyWorkDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.reCalculateTotalBalance(dailyWorkDto);
	}

	@Override
	public SSPurchaseDto createPurchase(SSPurchaseDto ssPurchaseDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createPurchase(ssPurchaseDto);
	}

	@Override
	public List<SSPurchaseDto> listPurchase(SSPurchaseDto ssPurchaseDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listPurchase(ssPurchaseDto);
	}

	@Override
	public SSPurchaseDto deletePurchase(SSPurchaseDto ssPurchaseDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deletePurchase(ssPurchaseDto);
	}

	@Override
	public SSPurchaseDto createPurchaseCategory(SSPurchaseDto SSPurchaseDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createPurchaseCategory(SSPurchaseDto);
	}

	@Override
	public List<SSPurchaseDto> listPurchaseCategory(SSPurchaseDto SSPurchaseDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listPurchaseCategory(SSPurchaseDto);
	}

	@Override
	public SSPurchaseDto deletePurchaseCategory(SSPurchaseDto SSPurchaseDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deletePurchaseCategory(SSPurchaseDto);
	}

	@Override
	public List<SSCategoryDto> listSSCategory(SSCategoryDto ssCategoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listSSCategory(ssCategoryDto);
	}

	@Override
	public SSCategoryDto deleteSSCategory(SSCategoryDto ssCategoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteSSCategory(ssCategoryDto);
	}

	@Override
	public SSCategoryDto createSSCategory(SSCategoryDto ssCategoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createSSCategory(ssCategoryDto);
	}

	@Override
	public SpendMoneyDto deleteSpendMoney(SpendMoneyDto spendMoneyDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteSpendMoney(spendMoneyDto);
	}

	@Override
	public ReceiveMoneyDto deleteReceiveMoney(ReceiveMoneyDto receiveMoneyDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteReceiveMoney(receiveMoneyDto);
	}

	@Override
	public List<SSPurchaseDto> listPurchaseNearingPayment(SSPurchaseDto SSPurchaseDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listPurchaseNearingPayment(SSPurchaseDto);
	}

	@Override
	public SSInvoiceDto deleteInvoice(SSInvoiceDto ssInvoiceDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteInvoice(ssInvoiceDto);
	}

	@Override
	public SSTourDto createTour(SSTourDto ssTourDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createTour(ssTourDto);
	}

	@Override
	public List<SSTourDto> listTour(SSTourDto ssTourDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listTour(ssTourDto);
	}

	@Override
	public SSTourDto deleteTour(SSTourDto ssTourDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteTour(ssTourDto);
	}

	@Override
	public VehicleDto createVehicle(VehicleDto vehicleDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createVehicle(vehicleDto);
	}

	@Override
	public List<VehicleDto> listVehicle(VehicleDto vehicleDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listVehicle(vehicleDto);
	}

	@Override
	public VehicleDto deleteVehicle(VehicleDto vehicleDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteVehicle(vehicleDto);
	}

	@Override
	public SSWorkCategoryDto deleteWorkCategory(SSWorkCategoryDto ssWorkCategoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteWorkCategory(ssWorkCategoryDto);
	}

	@Override
	public SSContactDto createContact(SSContactDto ssContactDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createContact(ssContactDto);
	}

	@Override
	public List<SSContactDto> listContact(SSContactDto ssContactDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listContact(ssContactDto);
	}

	@Override
	public SSContactDto deleteContact(SSContactDto ssContactDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteContact(ssContactDto);
	}

	@Override
	public SSContactDto getContactDetails(SSContactDto ssContactDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getContactDetails(ssContactDto);
	}

	@Override
	public CompanyEmployeeDto createCompanyEmployee(CompanyEmployeeDto companyEmployeeDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createCompanyEmployee(companyEmployeeDto);
	}

	@Override
	public List<CompanyEmployeeDto> listCompanyEmployee(CompanyEmployeeDto companyEmployeeDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listCompanyEmployee(companyEmployeeDto);
	}

	@Override
	public CompanyEmployeeDto deleteCompanyEmployee(CompanyEmployeeDto companyEmployeeDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteCompanyEmployee(companyEmployeeDto);
	}

	@Override
	public CompanyEmployeeDto getCompanyEmployeeDetails(CompanyEmployeeDto companyEmployeeDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getCompanyEmployeeDetails(companyEmployeeDto);
	}

	@Override
	public SSInventoryDto createInventory(SSInventoryDto ssInventoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createInventory(ssInventoryDto);
	}

	@Override
	public SSInventoryDto editInventory(SSInventoryDto ssInventoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.editInventory(ssInventoryDto);
	}

	@Override
	public List<SSInventoryDto> listInventory(SSInventoryDto ssInventoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listInventory(ssInventoryDto);
	}

	@Override
	public SSInventoryDto getInventoryDetail(SSInventoryDto ssInventoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getInventoryDetail(ssInventoryDto);
	}

	@Override
	public List<SSInventoryDto> searchTicket(SSInventoryDto ssInventoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.searchTicket(ssInventoryDto);
	}

	@Override
	public SSInventoryDto deleteInventory(SSInventoryDto ssInventoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteInventory(ssInventoryDto);
	}

	public SSTourInvoiceDto createTourInvoice(SSTourInvoiceDto ssTourInvoiceDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createTourInvoice(ssTourInvoiceDto);
	}

	@Override
	public List<SSTourInvoiceDto> listTourInvoice(SSTourInvoiceDto ssInvoiceDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listTourInvoice(ssInvoiceDto);
	}

	@Override
	public SSTourInvoiceDto editTourInvoice(SSTourInvoiceDto ssInvoiceDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.editTourInvoice(ssInvoiceDto);
	}

	@Override
	public SSTourInvoiceDto deleteTourInvoice(SSTourInvoiceDto ssInvoiceDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteTourInvoice(ssInvoiceDto);
	}

	@Override
	public SSTourInvoiceDto getTourInvoiceDetails(SSTourInvoiceDto ssInvoiceDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getTourInvoiceDetails(ssInvoiceDto);
	}

	@Override
	public SSDataEntryDto createDataEntry(SSDataEntryDto ssDataEntryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createDataEntry(ssDataEntryDto);
	}

	@Override
	public SSDataEntryDto editDataEntry(SSDataEntryDto ssDataEntryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.editDataEntry(ssDataEntryDto);
	}

	@Override
	public SSDataEntryDto deleteDataEntry(SSDataEntryDto ssDataEntryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.deleteDataEntry(ssDataEntryDto);
	}

	@Override
	public List<SSDataEntryDto> listDataEntry(SSDataEntryDto ssDataEntryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.listDataEntry(ssDataEntryDto);
	}

	@Override
	public SSInventoryDto generateTicketBarcode(SSInventoryDto ssInventoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.generateTicketBarcode(ssInventoryDto);
	}

	@Override
	public EmailDto sendBulkEmail(EmailDto emailDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		
		switch (emailDto.getEmailFrom()) {
		case "STR":			//SilverStar
			emailDto.setUserName("office@ssbusinesssetup.com");
			emailDto.setPassword("ParmarTour@1971");
			emailDto.setHost("sg2plzcpnl506028.prod.sin2.secureserver.net");
			emailDto.setPort("465");
			return accountsService.sendBulkEmail(emailDto);
		case "PMR":			//Parmartours
			emailDto.setUserName("reservations@parmartours.com");
			emailDto.setPassword("Reservation@P2024");
			emailDto.setHost("sg2plzcpnl506028.prod.sin2.secureserver.net");
			emailDto.setPort("465");
			return accountsService.sendBulkEmail(emailDto);
		case "TLP":			//TravelPack365
			emailDto.setUserName("sales@travelpack365.com");
			emailDto.setPassword("TPsales@123");
			emailDto.setHost("sg2plzcpnl506028.prod.sin2.secureserver.net");
			emailDto.setPort("465");
			return accountsService.sendBulkEmail(emailDto);
		case "TRV":			//Tour Visionary
			emailDto.setUserName("booking@tourvisionary.com");
			emailDto.setPassword("TOURbooking@2025");
			emailDto.setHost("smtppro.zoho.com");
			emailDto.setPort("465");
			return accountsService.sendBulkEmail(emailDto);
		case "PAR":			//Tour Visionary
			emailDto.setUserName("parmartoursdubai@gmail.com");
			emailDto.setPassword("pejpchtkvtqxmzjg");
			emailDto.setHost("smtp.gmail.com");
			emailDto.setPort("587");
			return accountsService.sendBulkEmail(emailDto);
		default:
			return accountsService.sendBulkEmail(emailDto);
		}
	}

	@Override
	public List<SSInventoryDto> searchSendTo(SSInventoryDto ssInventoryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.searchSendTo(ssInventoryDto);
	}

	@Override
	public DailyEntryDto createDailyEntry(DailyEntryDto dailyEntryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.createDailyEntry(dailyEntryDto);
	}

	@Override
	public DailyEntryDto getDailyEntry(DailyEntryDto dailyEntryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getDailyEntry(dailyEntryDto);
	}

	@Override
	public List<DailyEntryDto> getDailyEntryList(DailyEntryDto dailyEntryDto) throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getDailyEntryList(dailyEntryDto);
	}

	@Override
	public List<CompanyName> getCompanyNameList() throws Exception {
		AccountsService accountsService = serviceProvider.getAccountsService("");
		return accountsService.getCompanyNameList()	;
	}
	
}
