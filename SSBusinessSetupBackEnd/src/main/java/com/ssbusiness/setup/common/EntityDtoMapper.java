package com.ssbusiness.setup.common;

import java.text.ParseException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ssbusiness.setup.dto.CompanyDto;
import com.ssbusiness.setup.dto.CompanyEmployeeDto;
import com.ssbusiness.setup.dto.DailyEntryDto;
import com.ssbusiness.setup.dto.DailyWorkDto;
import com.ssbusiness.setup.dto.ReceiveMoneyDto;
import com.ssbusiness.setup.dto.SSCategoryDto;
import com.ssbusiness.setup.dto.SSCompanyListDto;
import com.ssbusiness.setup.dto.SSContactDto;
import com.ssbusiness.setup.dto.SSDataEntryDto;
import com.ssbusiness.setup.dto.SSInventoryDto;
import com.ssbusiness.setup.dto.SSInvoiceDto;
import com.ssbusiness.setup.dto.SSPurchaseDto;
import com.ssbusiness.setup.dto.SSTourDto;
import com.ssbusiness.setup.dto.SSTourItenaryDto;
import com.ssbusiness.setup.dto.SSTourPackageDto;
import com.ssbusiness.setup.dto.SSTourInvoiceDto;
import com.ssbusiness.setup.dto.SSTransactionDto;
import com.ssbusiness.setup.dto.SSUserDetailsDto;
import com.ssbusiness.setup.dto.SSVisaDto;
import com.ssbusiness.setup.dto.SSWorkCategoryDto;
import com.ssbusiness.setup.dto.SpendMoneyDto;
import com.ssbusiness.setup.dto.UserDetailsDto;
import com.ssbusiness.setup.dto.VehicleDto;
import com.ssbusiness.setup.entity.Company;
import com.ssbusiness.setup.entity.CompanyEmployee;
import com.ssbusiness.setup.entity.DailyEntry;
import com.ssbusiness.setup.entity.DailyWork;
import com.ssbusiness.setup.entity.ReceiveMoney;
import com.ssbusiness.setup.entity.SSCategory;
import com.ssbusiness.setup.entity.SSCompanyList;
import com.ssbusiness.setup.entity.SSContact;
import com.ssbusiness.setup.entity.SSDataEntry;
import com.ssbusiness.setup.entity.SSInventory;
import com.ssbusiness.setup.entity.SSInvoice;
import com.ssbusiness.setup.entity.SSPurchase;
import com.ssbusiness.setup.entity.SSTour;
import com.ssbusiness.setup.entity.SSTourItenary;
import com.ssbusiness.setup.entity.SSTourPackage;
import com.ssbusiness.setup.entity.SSTourInvoice;
import com.ssbusiness.setup.entity.SSTransaction;
import com.ssbusiness.setup.entity.SSUserDetails;
import com.ssbusiness.setup.entity.SSVisa;
import com.ssbusiness.setup.entity.SSWorkCategory;
import com.ssbusiness.setup.entity.SpendMoney;
import com.ssbusiness.setup.entity.UserDetails;
import com.ssbusiness.setup.entity.Vehicle;


@Component
public class EntityDtoMapper {

	@Autowired
    private ModelMapper modelMapper;
	
	
	public SSUserDetailsDto convertToDto(SSUserDetails SSUserDetails) {
		SSUserDetailsDto SSUserDetailsDto = modelMapper.map(SSUserDetails, SSUserDetailsDto.class);
	    return SSUserDetailsDto;
	}
	
	public SSUserDetails convertToEntity(SSUserDetailsDto SSUserDetailsDto) throws ParseException {
		SSUserDetails SSUserDetails = modelMapper.map(SSUserDetailsDto, SSUserDetails.class);

	    return SSUserDetails;
	}
	
	public CompanyDto convertToDto(Company Company) {
		CompanyDto CompanyDto = modelMapper.map(Company, CompanyDto.class);
	    return CompanyDto;
	}
	
	public Company convertToEntity(CompanyDto CompanyDto) throws ParseException {
		Company Company = modelMapper.map(CompanyDto, Company.class);
	    return Company;
	}
	
	public SSTransactionDto convertToDto(SSTransaction SSTransaction) {
		SSTransactionDto SSTransactionDto = modelMapper.map(SSTransaction, SSTransactionDto.class);
	    return SSTransactionDto;
	}
	
	public SSTransaction convertToEntity(SSTransactionDto SSTransactionDto) throws ParseException {
		SSTransaction SSTransaction = modelMapper.map(SSTransactionDto, SSTransaction.class);
	    return SSTransaction;
	}
	
	public ReceiveMoneyDto convertToDto(ReceiveMoney ReceiveMoney) {
		ReceiveMoneyDto ReceiveMoneyDto = modelMapper.map(ReceiveMoney, ReceiveMoneyDto.class);
	    return ReceiveMoneyDto;
	}
	
	public ReceiveMoney convertToEntity(ReceiveMoneyDto ReceiveMoneyDto) throws ParseException {
		ReceiveMoney ReceiveMoney = modelMapper.map(ReceiveMoneyDto, ReceiveMoney.class);
	    return ReceiveMoney;
	}
	
	public SpendMoneyDto convertToDto(SpendMoney SpendMoney) {
		SpendMoneyDto SpendMoneyDto = modelMapper.map(SpendMoney, SpendMoneyDto.class);
	    return SpendMoneyDto;
	}
	
	public SpendMoney convertToEntity(SpendMoneyDto SpendMoneyDto) throws ParseException {
		SpendMoney SpendMoney = modelMapper.map(SpendMoneyDto, SpendMoney.class);
	    return SpendMoney;
	}
	
	public SSInvoiceDto convertToDto(SSInvoice SSInvoice) {
		SSInvoiceDto SSInvoiceDto = modelMapper.map(SSInvoice, SSInvoiceDto.class);
	    return SSInvoiceDto;
	}
	
	public SSInvoice convertToEntity(SSInvoiceDto SSInvoiceDto) throws ParseException {
		SSInvoice SSInvoice = modelMapper.map(SSInvoiceDto, SSInvoice.class);
	    return SSInvoice;
	}
	
	public DailyWorkDto convertToDto(DailyWork DailyWork) {
		DailyWorkDto DailyWorkDto = modelMapper.map(DailyWork, DailyWorkDto.class);
	    return DailyWorkDto;
	}
	
	public DailyWork convertToEntity(DailyWorkDto DailyWorkDto) throws ParseException {
		DailyWork DailyWork = modelMapper.map(DailyWorkDto, DailyWork.class);
	    return DailyWork;
	}
	
	public UserDetailsDto convertToDto(UserDetails UserDetails) {
		UserDetailsDto UserDetailsDto = modelMapper.map(UserDetails, UserDetailsDto.class);
	    return UserDetailsDto;
	}
	
	public UserDetails convertToEntity(UserDetailsDto UserDetailsDto) throws ParseException {
		UserDetails UserDetails = modelMapper.map(UserDetailsDto, UserDetails.class);
	    return UserDetails;
	}
	
	public SSWorkCategoryDto convertToDto(SSWorkCategory SSWorkCategory) {
		SSWorkCategoryDto SSWorkCategoryDto = modelMapper.map(SSWorkCategory, SSWorkCategoryDto.class);
	    return SSWorkCategoryDto;
	}
	
	public SSWorkCategory convertToEntity(SSWorkCategoryDto SSWorkCategoryDto) throws ParseException {
		SSWorkCategory SSWorkCategory = modelMapper.map(SSWorkCategoryDto, SSWorkCategory.class);
	    return SSWorkCategory;
	}
	
	public SSCompanyListDto convertToDto(SSCompanyList SSCompanyList) {
		SSCompanyListDto SSCompanyListDto = modelMapper.map(SSCompanyList, SSCompanyListDto.class);
	    return SSCompanyListDto;
	}
	
	public SSCompanyList convertToEntity(SSCompanyListDto SSCompanyListDto) throws ParseException {
		SSCompanyList SSCompanyList = modelMapper.map(SSCompanyListDto, SSCompanyList.class);
	    return SSCompanyList;
	}
	
	public SSVisaDto convertToDto(SSVisa SSVisa) {
		SSVisaDto SSVisaDto = modelMapper.map(SSVisa, SSVisaDto.class);
	    return SSVisaDto;
	}
	
	public SSVisa convertToEntity(SSVisaDto SSVisaDto) throws ParseException {
		SSVisa SSVisa = modelMapper.map(SSVisaDto, SSVisa.class);
	    return SSVisa;
	}
	
	public SSPurchaseDto convertToDto(SSPurchase SSPurchase) {
		SSPurchaseDto SSPurchaseDto = modelMapper.map(SSPurchase, SSPurchaseDto.class);
	    return SSPurchaseDto;
	}
	
	public SSPurchase convertToEntity(SSPurchaseDto SSPurchaseDto) throws ParseException {
		SSPurchase SSPurchase = modelMapper.map(SSPurchaseDto, SSPurchase.class);
	    return SSPurchase;
	}
	
	public SSCategoryDto convertToDto(SSCategory SSCategory) {
		SSCategoryDto SSCategoryDto = modelMapper.map(SSCategory, SSCategoryDto.class);
	    return SSCategoryDto;
	}
	
	public SSCategory convertToEntity(SSCategoryDto SSCategoryDto) throws ParseException {
		SSCategory SSCategory = modelMapper.map(SSCategoryDto, SSCategory.class);
	    return SSCategory;
	}
	
	public SSTourDto convertToDto(SSTour SSTour) {
		SSTourDto SSTourDto = modelMapper.map(SSTour, SSTourDto.class);
	    return SSTourDto;
	}
	
	public SSTour convertToEntity(SSTourDto SSTourDto) throws ParseException {
		SSTour SSTour = modelMapper.map(SSTourDto, SSTour.class);
	    return SSTour;
	}
	
	public VehicleDto convertToDto(Vehicle Vehicle) {
		VehicleDto VehicleDto = modelMapper.map(Vehicle, VehicleDto.class);
	    return VehicleDto;
	}
	
	public Vehicle convertToEntity(VehicleDto VehicleDto) throws ParseException {
		Vehicle Vehicle = modelMapper.map(VehicleDto, Vehicle.class);
	    return Vehicle;
	}
	
	public SSContactDto convertToDto(SSContact SSContact) {
		SSContactDto SSContactDto = modelMapper.map(SSContact, SSContactDto.class);
	    return SSContactDto;
	}
	
	public SSContact convertToEntity(SSContactDto SSContactDto) throws ParseException {
		SSContact SSContact = modelMapper.map(SSContactDto, SSContact.class);
	    return SSContact;
	}
	
	public CompanyEmployeeDto convertToDto(CompanyEmployee CompanyEmployee) {
		CompanyEmployeeDto CompanyEmployeeDto = modelMapper.map(CompanyEmployee, CompanyEmployeeDto.class);
	    return CompanyEmployeeDto;
	}
	
	public CompanyEmployee convertToEntity(CompanyEmployeeDto CompanyEmployeeDto) throws ParseException {
		CompanyEmployee CompanyEmployee = modelMapper.map(CompanyEmployeeDto, CompanyEmployee.class);
	    return CompanyEmployee;
	}
	
	public SSInventoryDto convertToDto(SSInventory SSInventory) {
		SSInventoryDto SSInventoryDto = modelMapper.map(SSInventory, SSInventoryDto.class);
	    return SSInventoryDto;
	}
	
	public SSInventory convertToEntity(SSInventoryDto SSInventoryDto) throws ParseException {
		SSInventory SSInventory = modelMapper.map(SSInventoryDto, SSInventory.class);
	    return SSInventory;
	}
	
	public SSTourPackageDto convertToDto(SSTourPackage SSTourPackage) {
		SSTourPackageDto SSTourPackageDto = modelMapper.map(SSTourPackage, SSTourPackageDto.class);
	    return SSTourPackageDto;
	}
	
	public SSTourPackage convertToEntity(SSTourPackageDto SSTourPackageDto) throws ParseException {
		SSTourPackage SSTourPackage = modelMapper.map(SSTourPackageDto, SSTourPackage.class);
	    return SSTourPackage;
	}
	
	public SSTourItenaryDto convertToDto(SSTourItenary SSTourItenary) {
		SSTourItenaryDto SSTourItenaryDto = modelMapper.map(SSTourItenary, SSTourItenaryDto.class);
	    return SSTourItenaryDto;
	}
	
	public SSTourItenary convertToEntity(SSTourItenaryDto SSTourItenaryDto) throws ParseException {
		SSTourItenary SSTourItenary = modelMapper.map(SSTourItenaryDto, SSTourItenary.class);
	    return SSTourItenary;
	}
	public SSTourInvoiceDto convertToDto(SSTourInvoice SSTourInvoice) {
		SSTourInvoiceDto SSTourInvoiceDto = modelMapper.map(SSTourInvoice, SSTourInvoiceDto.class);
	    return SSTourInvoiceDto;
	}
	
	public SSTourInvoice convertToEntity(SSTourInvoiceDto SSTourInvoiceDto) throws ParseException {
		SSTourInvoice SSTourInvoice = modelMapper.map(SSTourInvoiceDto, SSTourInvoice.class);
	    return SSTourInvoice;
	}
	public SSDataEntryDto convertToDto(SSDataEntry SSDataEntry) {
		SSDataEntryDto SSDataEntryDto = modelMapper.map(SSDataEntry, SSDataEntryDto.class);
	    return SSDataEntryDto;
	}
	
	public SSDataEntry convertToEntity(SSDataEntryDto SSDataEntryDto) throws ParseException {
		SSDataEntry SSDataEntry = modelMapper.map(SSDataEntryDto, SSDataEntry.class);
	    return SSDataEntry;
	}
	
	public DailyEntryDto convertToDto(DailyEntry DailyEntry) {
		DailyEntryDto DailyEntryDto = modelMapper.map(DailyEntry, DailyEntryDto.class);
	    return DailyEntryDto;
	}
	
	public DailyEntry convertToEntity(DailyEntryDto DailyEntryDto) throws ParseException {
		DailyEntry DailyEntry = modelMapper.map(DailyEntryDto, DailyEntry.class);
	    return DailyEntry;
	}
	
}
