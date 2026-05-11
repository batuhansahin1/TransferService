package com.walletProject.transferService.business.abstracts;

import com.walletProject.transferService.business.requests.TransferRequest;
import com.walletProject.transferService.business.responses.TransferResponse;

public interface TransferService {

	TransferResponse initiateTransfer(TransferRequest request);

}
