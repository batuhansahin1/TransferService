package com.walletProject.transferService.core.utilities.errors;

public class InvalidIbanException extends RuntimeException {

	public InvalidIbanException(String message) {
		super(message);
	}
}
