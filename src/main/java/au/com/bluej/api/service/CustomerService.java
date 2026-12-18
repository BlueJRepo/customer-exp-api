package au.com.bluej.api.service;

import java.util.List;

import au.com.bluej.api.model.Customer;

public interface CustomerService {
	
	public Customer getCustomerByCustomerId(String customerId);

	public List<Customer> listCustomers();
}
