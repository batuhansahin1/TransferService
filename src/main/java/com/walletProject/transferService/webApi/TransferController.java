package com.walletProject.transferService.webApi;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.walletProject.transferService.business.abstracts.TransferService;
import com.walletProject.transferService.business.requests.TransferRequest;
import com.walletProject.transferService.business.responses.TransferResponse;
import com.walletProject.transferService.models.entities.Transfer;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/transfers")
@RequiredArgsConstructor
public class TransferController {

	private final TransferService transferService;
	

	
	@PostMapping("/initiate")
	public ResponseEntity<TransferResponse> initiateTransfer(@RequestBody TransferRequest transferRequest){
		
		TransferResponse transferResponse=transferService.initiateTransfer(transferRequest);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(transferResponse);
	}
	
	
}
