package com.walletProject.transferService.core.utilities.errors;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler
	public ResponseEntity<Map<String,Object>> handleInvalidIban(InvalidIbanException ex){
		
		Map<String,Object> errorResponse=new HashMap<>();
		errorResponse.put("timestamp", LocalDate.now());
		errorResponse.put("status", HttpStatus.BAD_REQUEST);
		errorResponse.put("error", "Bad Request");
		errorResponse.put("message", ex.getMessage());
		return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler
	public ResponseEntity<Map<String,Object>> handleServiceUnavailable(ServiceIsUnavailableException ex){
		
		Map<String,Object> errorResponse=new HashMap<>();
		errorResponse.put("timestamp", LocalDate.now());
		errorResponse.put("status", HttpStatus.SERVICE_UNAVAILABLE);
		errorResponse.put("error", "Service is unavailable");
		errorResponse.put("message", ex.getMessage());
		
		return new ResponseEntity<>(errorResponse,HttpStatus.SERVICE_UNAVAILABLE);
	}
}
