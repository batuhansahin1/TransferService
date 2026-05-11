package com.walletProject.transferService.messaging.abstracts;

import com.walletProject.transferService.models.entities.Transfer;

public interface TransferEventPublisher {

	
	void publishTransferCreatedEvent(Transfer transfer);
}
