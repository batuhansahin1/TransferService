package com.walletProject.transferService.business.requests;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TransferRequest {

	@Positive(message = "Transfer miktarı sıfırdan büyük olmalıdır")
	private BigDecimal amount;
	
	@NotBlank(message = "Alıcı IBAN boş olamaz")
	private String receiverIban;
	@NotBlank(message = "Gönderen IBAN boş olamaz")
	private String senderIban;
}
