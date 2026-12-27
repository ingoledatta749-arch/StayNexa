package com.staynexa.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Hotel")
public class Hotel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="HOTEL_ID")
	private Long hotelId;
	
	@Column(name="HOTEL_NAME",nullable = false, length = 100)
	private String hotelName;
	
	@Column(name="ADDRESS",nullable = false, length = 255)
	private String address;
	
	@Column(name="CITY",nullable = false, length = 100)
	private String city;
	
	@Column(name="STATE", length = 100)
	private String state;
	
	@Column(name="PHONE", length = 15)
	private String phone;
	
	@Column(name="EMAIL",unique = true, length = 100)
	private String email;
	
	@Column(name="DESCRIPTION", length = 500)
	private String description;
	
	@Column(name="STATUS",nullable = false, length = 20)
	private String status = "ACTIVE";
	
	@Column(name="CREATED_AT")
	private LocalDateTime createdAt;
	
	public Hotel() {
		
	}

	public Long getHotelId() {
		return hotelId;
	}

	public void setHotelId(Long hotelId) {
		this.hotelId = hotelId;
	}

	public String getHotelName() {
		return hotelName;
	}

	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
	
	

}
