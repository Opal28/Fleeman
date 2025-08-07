package com.example.dto;

import java.util.List;

public class UserBookingRequestDTO {
    private UserDetailsDTO userDetails;
    private String pickupDate;
    private String returnDate;
    private String vehicleId;
    private float rate;
    private String rateType;
    private List<String> selectedAddons;
	public List<String> getSelectedAddons() {
		return selectedAddons;
	}
	public void setSelectedAddons(List<String> selectedAddons) {
		this.selectedAddons = selectedAddons;
	}
	public UserDetailsDTO getUserDetails() {
		return userDetails;
	}
	public void setUserDetails(UserDetailsDTO userDetails) {
		this.userDetails = userDetails;
	}
	public String getPickupDate() {
		return pickupDate;
	}
	public void setPickupDate(String pickupDate) {
		this.pickupDate = pickupDate;
	}
	public String getReturnDate() {
		return returnDate;
	}
	public void setReturnDate(String returnDate) {
		this.returnDate = returnDate;
	}
	public String getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(String vehicleId) {
		this.vehicleId = vehicleId;
	}
	public float getRate() {
		return rate;
	}
	public void setRate(float rate) {
		this.rate = rate;
	}
	public String getRateType() {
		return rateType;
	}
	public void setRateType(String rateType) {
		this.rateType = rateType;
	}
    
    
}
