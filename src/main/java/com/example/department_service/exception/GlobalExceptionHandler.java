package com.example.department_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.department_service.controller.dto.ErrorMessageResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<ErrorMessageResponse> handleDepartmentNotFound(DepartmentNotFoundException ex) {
        ErrorMessageResponse error = ErrorMessageResponse.builder()
        		.errorCode("ERR2")
        		.message(ex.getMessage())
        		.build();
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessageResponse> handleGenericException(Exception ex) {
        ErrorMessageResponse error = ErrorMessageResponse.builder()
        		.errorCode("ERR1")
        		.message("Unexpected Error")
        		.build();
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
}
