package com.walletProject.transferService.business.rules;

import org.springframework.stereotype.Service;

import com.walletProject.transferService.repository.TransferRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class TransferBusinessRules {

	private final TransferRepository transferRepository;
	
	public void isIbanExists(String ibanNumber) {
		
		if(!transferRepository.existsBySenderIban(ibanNumber)||
				this.transferRepository.existsByReceiverIban(ibanNumber)) {
			throw new RuntimeException("Bu iban kayıtlı değil");
		}
	}

	public void isTransferReferanceExists(String transferReferenceId) {
		
		if(!transferRepository.existsByTransferReferenceId(transferReferenceId))
		{
			throw new RuntimeException("Transfer bulunamadı: " + transferReferenceId);
		}
	}
	
}
