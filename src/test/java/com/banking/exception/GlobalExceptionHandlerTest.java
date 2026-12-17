
package com.banking.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.core.MethodParameter;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    void handleResourceNotFoundShouldReturn404() {
        ResourceNotFoundException exception =
                new ResourceNotFoundException("Customer not found with ID: 99");

        ResponseEntity<Map<String, Object>> response =
                handler.handleResourceNotFound(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(404, response.getBody().get("status"));
        assertEquals("Not Found", response.getBody().get("error"));
        assertEquals(
                "Customer not found with ID: 99",
                response.getBody().get("message")
        );
        assertNotNull(response.getBody().get("timestamp"));
    }

    @Test
    void handleValidationErrorsShouldReturn400() throws NoSuchMethodException {
        CustomerValidationTarget target = new CustomerValidationTarget();

        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(target, "customerDTO");

        bindingResult.addError(
                new FieldError(
                        "customerDTO",
                        "email",
                        "Please provide a valid email address"
                )
        );

        MethodParameter parameter = new MethodParameter(
                CustomerValidationTarget.class.getDeclaredMethod("validate"),
                -1
        );

        MethodArgumentNotValidException exception =
                new MethodArgumentNotValidException(parameter, bindingResult);

        ResponseEntity<Map<String, Object>> response =
                handler.handleValidationErrors(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().get("status"));
        assertEquals("Bad Request", response.getBody().get("error"));

        Map<String, String> messages =
                (Map<String, String>) response.getBody().get("messages");

        assertEquals(
                "Please provide a valid email address",
                messages.get("email")
        );
        assertNotNull(response.getBody().get("timestamp"));
    }

    static class CustomerValidationTarget {
        public void validate() {}
    }
}
