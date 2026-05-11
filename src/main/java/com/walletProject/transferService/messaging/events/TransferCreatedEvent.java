package com.walletProject.transferService.messaging.events;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferCreatedEvent {

	// İzlenebilirlik (Correlation) için çok kritik!
    private String transferReferenceId; 
    
    private String senderIban;
    private String receiverIban;
    private BigDecimal amount;
}
