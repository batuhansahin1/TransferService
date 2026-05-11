package com.walletProject.transferService.business.responses;

import com.walletProject.transferService.models.enums.TransferStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferResponse {

	
	private String transferReferenceId;
	private TransferStatus status;
	private String message;
	
}
