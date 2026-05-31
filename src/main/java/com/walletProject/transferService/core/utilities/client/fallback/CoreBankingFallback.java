package com.walletProject.transferService.core.utilities.client.fallback;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import com.walletProject.transferService.core.utilities.client.BankingClient;
import com.walletProject.transferService.core.utilities.errors.ServiceIsUnavailableException;

@Component
public class CoreBankingFallback implements BankingClient {

	private static final Logger log=LoggerFactory.getLogger(CoreBankingFallback.class);
	@Override
	public boolean checkIbanExists(String iban) {
		throw new ServiceIsUnavailableException("Core Banking servisine ulaşılamıyor! Fallback devreye girdi.");
	}

}
