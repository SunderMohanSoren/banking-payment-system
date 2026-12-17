
package com.banking.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerDTOTest {

    @Test
    void defaultConstructorShouldCreateEmptyDTO() {
        CustomerDTO dto = new CustomerDTO();

        assertNull(dto.getId());
        assertNull(dto.getName());
        assertNull(dto.getEmail());
        assertNull(dto.getPhone());
    }

    @Test
    void parameterizedConstructorShouldSetAllFields() {
        CustomerDTO dto = new CustomerDTO(
                1L,
                "Rahul",
                "rahul@gmail.com",
                "9876543210"
        );

        assertEquals(1L, dto.getId());
        assertEquals("Rahul", dto.getName());
        assertEquals("rahul@gmail.com", dto.getEmail());
        assertEquals("9876543210", dto.getPhone());
    }

    @Test
    void settersShouldUpdateAllFields() {
        CustomerDTO dto = new CustomerDTO();

        dto.setId(2L);
        dto.setName("Amit");
        dto.setEmail("amit@gmail.com");
        dto.setPhone("9876543211");

        assertEquals(2L, dto.getId());
        assertEquals("Amit", dto.getName());
        assertEquals("amit@gmail.com", dto.getEmail());
        assertEquals("9876543211", dto.getPhone());
    }
}
