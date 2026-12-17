
package com.banking.service;

import com.banking.exception.ResourceNotFoundException;
import com.banking.entity.Customer;
import com.banking.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer createCustomer(Customer customer) {
        return repository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomerById(Long id) {
    return repository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "Customer not found with ID: " + id
                )
            );
     }

    public Customer updateCustomer(Long id, Customer updated) {
        Customer customer = getCustomerById(id);

        customer.setName(updated.getName());
        customer.setEmail(updated.getEmail());
        customer.setPhone(updated.getPhone());

        return repository.save(customer);
    }

    public void deleteCustomer(Long id) {
        Customer customer = getCustomerById(id);
        repository.delete(customer);
    }
}
