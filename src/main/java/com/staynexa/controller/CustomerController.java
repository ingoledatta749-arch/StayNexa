package com.staynexa.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.staynexa.entity.Customer;
import com.staynexa.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	private final CustomerService customerService;
	
	public CustomerController(CustomerService customerService) {
		this.customerService= customerService;
	}
	
	// Create customer
	@PostMapping
	public ResponseEntity<Customer>saveCustomer(@RequestBody Customer customer){
		 Customer saveCustomer = customerService.saveCustomer(customer);
		 return new ResponseEntity<>(saveCustomer, HttpStatus.CREATED);
		 
	}
	
	// Get all customers
	@GetMapping
	public ResponseEntity<List<Customer>>getAllCustomers(){
		List<Customer> customers = customerService.findAll();
		return ResponseEntity.ok(customers);
	}
	
	 // Get customer by ID
	@GetMapping("/{id}")
	public ResponseEntity<Customer> getCustomerById(@PathVariable Long id){
		Customer customers = customerService.getCustomerById(id);
		return ResponseEntity.ok(customers);
	}
	
	// Get customer by email
	@GetMapping("/email/{email}")
	public ResponseEntity<Customer> getCustomerByEmail(@PathVariable String email){
		Customer customer = customerService.getCustomerByEmail(email);
		
		if (customer == null) {
            return ResponseEntity.notFound().build();
        }
		
		return ResponseEntity.ok(customer);
	}

	 // Get customers by first name
	@GetMapping("/firstname/{firstName}")
	public ResponseEntity <List<Customer>> getCustomerByFirstName(@PathVariable String firstName){
		List<Customer> customers = customerService.getCustomerByFirstName(firstName);
		return ResponseEntity.ok(customers);
	}
	
	// Get customers by last name
	@GetMapping("/lastname/{lastName}")
	public ResponseEntity <List<Customer>> getCustomerByLastName(@PathVariable String lastName){
		List<Customer> customers = customerService.getCustomerByLastName(lastName);
		return ResponseEntity.ok(customers);
	}
	
	// Get customers by phone
	
	@GetMapping("/phone/{phone}")
	public ResponseEntity <List<Customer>> getCustomerByPhone(@PathVariable String phone){
		List<Customer> customers = customerService.getCustomerByPhone(phone);
		return ResponseEntity.ok(customers);
	}
	
	   // Update customer
	@PutMapping("/{id}")
	public ResponseEntity<Customer> updateCustomer(@PathVariable Long id,@RequestBody Customer customer){
		Customer updatedCustomer = customerService.updateCustomer(id, customer);
		return ResponseEntity.ok(updatedCustomer);
	}
	
	// Delete customer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
	
}
