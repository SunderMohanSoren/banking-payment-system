
package com.banking.service;

import com.banking.entity.Customer;
import com.banking.exception.ResourceNotFoundException;
import com.banking.repository.CustomerRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository repository;

    @InjectMocks
    private CustomerService customerService;

    private Customer customer;

    @BeforeEach
    void setUp() {
        customer = new Customer(
            "Test User",
            "test@example.com",
            "9876543210"
        );
        customer.setId(1L);
    }

    @Test
    void testCreateCustomer() {
        when(repository.save(customer)).thenReturn(customer);

        Customer result = customerService.createCustomer(customer);

        assertNotNull(result);
        assertEquals("Test User", result.getName());
        verify(repository, times(1)).save(customer);
    }

    @Test
    void testGetAllCustomers() {
        when(repository.findAll()).thenReturn(List.of(customer));

        List<Customer> result = customerService.getAllCustomers();

        assertEquals(1, result.size());
        assertEquals("Test User", result.get(0).getName());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testGetCustomerById() {
        when(repository.findById(1L)).thenReturn(Optional.of(customer));

        Customer result = customerService.getCustomerById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Test User", result.getName());
        verify(repository).findById(1L);
    }

    @Test
    void testGetCustomerByIdNotFound() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(
            ResourceNotFoundException.class,
            () -> customerService.getCustomerById(999L)
        );

        verify(repository).findById(999L);
    }

    @Test
    void testDeleteCustomer() {
        when(repository.findById(1L)).thenReturn(Optional.of(customer));

        customerService.deleteCustomer(1L);

        verify(repository).delete(customer);
    }
}
