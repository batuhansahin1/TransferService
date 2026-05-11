package com.walletProject.transferService.business.rules;

import com.walletProject.transferService.repository.TransferRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TransferBusinessRules {

	private final TransferRepository transferRepository;
	
	public void isIbanExists(String ibanNumber) {
		
		if(!transferRepository.existsByIbanNumber(ibanNumber)) {
			throw new RuntimeException("Bu iban kayıtlı değil");
		}
	}
	
}
