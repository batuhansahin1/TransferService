package com.walletProject.transferService.core.utilities.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.walletProject.transferService.core.utilities.client.fallback.CoreBankingFallback;


@FeignClient(name="COREBANKINGSERVICE",fallback=CoreBankingFallback.class)
public interface BankingClient {

	@GetMapping("api/v1/accounts/checkIbanExists/{iban}")
	boolean checkIbanExists(@PathVariable("iban") String iban);
}
