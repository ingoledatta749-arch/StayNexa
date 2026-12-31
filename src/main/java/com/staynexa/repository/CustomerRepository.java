package com.staynexa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.staynexa.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

	Customer findByEmail(String email);
	List<Customer> findByFirstName(String firstName);
	
	List<Customer> findByLastName(String lastName);
	List<Customer> findByPhone(String phone);
}
