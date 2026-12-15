package com.ssbusiness.setup.dto;

public class VehicleDto {

	private int vehicleId;
	private String vehicleType;
	private String vehicleBrand;
	private String model;
	private String fuelType;
	private String currentOdoMeter;
	private String lastDrivenBy;
	private String lastServiceDoneOn;
	private String lastServiceKms;
	private int errCode;
	private String errMessage;
	
	public int getErrCode() {
		return errCode;
	}
	public void setErrCode(int errCode) {
		this.errCode = errCode;
	}
	public String getErrMessage() {
		return errMessage;
	}
	public void setErrMessage(String errMessage) {
		this.errMessage = errMessage;
	}
	public int getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public String getVehicleBrand() {
		return vehicleBrand;
	}
	public void setVehicleBrand(String vehicleBrand) {
		this.vehicleBrand = vehicleBrand;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getFuelType() {
		return fuelType;
	}
	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}
	public String getCurrentOdoMeter() {
		return currentOdoMeter;
	}
	public void setCurrentOdoMeter(String currentOdoMeter) {
		this.currentOdoMeter = currentOdoMeter;
	}
	public String getLastDrivenBy() {
		return lastDrivenBy;
	}
	public void setLastDrivenBy(String lastDrivenBy) {
		this.lastDrivenBy = lastDrivenBy;
	}
	public String getLastServiceDoneOn() {
		return lastServiceDoneOn;
	}
	public void setLastServiceDoneOn(String lastServiceDoneOn) {
		this.lastServiceDoneOn = lastServiceDoneOn;
	}
	public String getLastServiceKms() {
		return lastServiceKms;
	}
	public void setLastServiceKms(String lastServiceKms) {
		this.lastServiceKms = lastServiceKms;
	}
	
	
}
