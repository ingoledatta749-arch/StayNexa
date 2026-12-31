package com.staynexa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.staynexa.entity.Customer;
import com.staynexa.repository.CustomerRepository;

@Service
public class CustomerService {
	
	private final CustomerRepository customerRepository;
	
	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	//save customers
	public Customer saveCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
	
	//Get all customer
	public List<Customer> findAll() {
		return customerRepository.findAll();
	}
	
	//Get cuctomer by id
	public Customer getCustomerById(Long id) {
		return customerRepository.findById(id)
				.orElseThrow(()->
				new RuntimeException("Customer Not Found With Id: "+id));
		
	}
	
	// Get customer by email
	public Customer getCustomerByEmail(String email) {
		return customerRepository.findByEmail(email);
	}
	
	//Get customer by first name
	
	public List<Customer> getCustomerByFirstName(String firstName){
		return customerRepository.findByFirstName(firstName);
	}
	//Get customer by last name
	public List<Customer> getCustomerByLastName(String lastName){
		return customerRepository.findByLastName(lastName);
	} 
	
	//Get customer by phone
	public List<Customer> getCustomerByPhone(String phone){
		return customerRepository.findByPhone(phone);
	}
	
	// Upadate customers
	public Customer updateCustomer(Long id, Customer updatedCustomer) {
		Customer existingCustomer = getCustomerById(id);
		
		existingCustomer.setFirstName(updatedCustomer.getFirstName());
		existingCustomer.setLastName(updatedCustomer.getLastName());
		existingCustomer.setEmail(updatedCustomer.getEmail());
        existingCustomer.setPhone(updatedCustomer.getPhone());
        existingCustomer.setAddress(updatedCustomer.getAddress());
        
        return customerRepository.save(existingCustomer);
	}
	
	public void deleteCustomer(Long id) {
		Customer customer = getCustomerById(id);
		customerRepository.delete(customer);
	}
}
