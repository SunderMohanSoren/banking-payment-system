
package com.banking.controller;

import com.banking.dto.CustomerDTO;
import com.banking.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;

@ExtendWith(MockitoExtension.class)
class CustomerControllerTest {

    @Mock
    private CustomerService customerService;

    @InjectMocks
    private CustomerController customerController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    private CustomerDTO customerDTO;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(customerController)
                .build();

        objectMapper = new ObjectMapper();

        customerDTO = new CustomerDTO(
                1L,
                "Rahul",
                "rahul@gmail.com",
                "9876543210"
        );
    }

    @Test
    void createCustomerShouldReturn201() throws Exception {
        when(customerService.createCustomer(any(CustomerDTO.class)))
                .thenReturn(customerDTO);

        mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customerDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Rahul"));

        verify(customerService).createCustomer(any(CustomerDTO.class));
    }

    @Test
    void getAllCustomersShouldReturnList() throws Exception {
        when(customerService.getAllCustomers())
                .thenReturn(List.of(customerDTO));

        mockMvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Rahul"));

        verify(customerService).getAllCustomers();
    }

    @Test
    void getCustomerByIdShouldReturnCustomer() throws Exception {
        when(customerService.getCustomerById(1L))
                .thenReturn(customerDTO);

        mockMvc.perform(get("/api/customers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.email").value("rahul@gmail.com"));

        verify(customerService).getCustomerById(1L);
    }

    @Test
    void updateCustomerShouldReturnUpdatedCustomer() throws Exception {
        when(customerService.updateCustomer(eq(1L), any(CustomerDTO.class)))
                .thenReturn(customerDTO);

        mockMvc.perform(put("/api/customers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customerDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rahul"));

        verify(customerService).updateCustomer(eq(1L), any(CustomerDTO.class));
    }

    @Test
    void deleteCustomerShouldReturn204() throws Exception {
        doNothing().when(customerService).deleteCustomer(1L);

        mockMvc.perform(delete("/api/customers/1"))
                .andExpect(status().isNoContent());

        verify(customerService).deleteCustomer(1L);
    }
}
