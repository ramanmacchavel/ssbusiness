package com.ssbusiness.setup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Vehicle")
public class Vehicle {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "vehicleId", updatable = false, nullable = false)
	private int vehicleId;
	private String vehicleType;
	private String vehicleBrand;
	private String model;
	private String fuelType;
	private String currentOdoMeter;
	private String lastDrivenBy;
	private String lastServiceDoneOn;
	private String lastServiceKms;
	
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
