package com.example.department_service.exception;

public class DepartmentNotFoundException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7544539885958443407L;

    public DepartmentNotFoundException(String errorMessage) {
        super(errorMessage);
    }

}
