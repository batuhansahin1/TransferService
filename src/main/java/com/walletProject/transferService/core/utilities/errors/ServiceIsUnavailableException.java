package com.walletProject.transferService.core.utilities.errors;



public class ServiceIsUnavailableException extends RuntimeException {

	public ServiceIsUnavailableException(String message) {
		super(message);
	}
}
