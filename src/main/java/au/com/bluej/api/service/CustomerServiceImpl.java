package au.com.bluej.api.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;
import org.springframework.stereotype.Service;
import au.com.bluej.api.model.Customer;

//import lombok.extern.slf4j.Slf4j;

@Service
//@Slf4j  Automatically injects: private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(PatientServiceImpl.class)
public class CustomerServiceImpl implements CustomerService {
	
	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(CustomerServiceImpl.class);

	private List<Customer> customerList = IntStream.range(1, 100)
												   .mapToObj(
														i -> new Customer("Customer_Name-" + i, "Customer_Email-" + i)
													)
												   .toList();
			
	@Override
	public Customer getCustomerByCustomerId(String customerId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Customer> listCustomers() {
		try {
			log.info("Thread sleeping .starts");
			Thread.sleep(1_000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			log.info("Thread sleeping .ends");
		}
		return customerList;
	}

	@Override
	public CompletableFuture<List<Customer>> listCustomerAsync() {
		log.info("listCustomerAsync .starts");
		CompletableFuture<List<Customer>>  listCustomerAsync = CompletableFuture.supplyAsync(() -> customerList, CompletableFuture.delayedExecutor(1_1000, TimeUnit.MILLISECONDS));
		log.info("listCustomerAsync .ends");
		return listCustomerAsync;
	}

}
