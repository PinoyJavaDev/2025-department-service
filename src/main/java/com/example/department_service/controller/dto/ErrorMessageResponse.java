package com.example.department_service.controller.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ErrorMessageResponse {
	private String errorCode;
	private String message;
}
