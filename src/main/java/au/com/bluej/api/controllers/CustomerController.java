package au.com.bluej.api.controllers;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//import lombok.extern.slf4j.Slf4j;

import au.com.bluej.api.model.Customer;
import au.com.bluej.api.service.CustomerService;

@RestController
@RequestMapping("/mgnt")
//@Slf4j Automatically injects: private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(CustomerController.class)
public class CustomerController {

	org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(CustomerController.class);
	
	@Autowired
	private CustomerService customerService;

	@GetMapping("/customers")
	public List<Customer> listCustomer() {
		log.info("listCustomer .start\n");
	    List<Customer> customerList = customerService.listCustomers();
	    log.info("listCustomer .end\n");
	    return customerList;
	}
	
	@GetMapping("/customers-async")
	public CompletableFuture<List<Customer>> listCustomerAsync() {
		log.info("listCustomerAsync .start\n");
		CompletableFuture<List<Customer>> customerList = customerService.listCustomerAsync();
	    log.info("listCustomerAsync .end\n");
	    return customerList;
	}
	
	@GetMapping("/customers/{customerId}")
	public Customer getCustomerByCustomerId(@PathVariable String customerId) {
	    return customerService.getCustomerByCustomerId(customerId);
	}

}
