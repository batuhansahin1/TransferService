package com.walletProject.transferService.business.abstracts;

import java.util.List;

import com.walletProject.transferService.business.requests.TransferRequest;
import com.walletProject.transferService.business.responses.TransferResponse;
import com.walletProject.transferService.models.entities.Transfer;


public interface TransferService {

	TransferResponse initiateTransfer(TransferRequest request);

	List<Transfer> getTransfersByEmail(String email);

}
