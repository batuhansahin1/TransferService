package com.walletProject.transferService.models.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.walletProject.transferService.models.enums.TransferStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Entity
@Table(name = "transfers", indexes = {
	    @Index(name = "idx_transfer_reference", columnList = "transferReferenceId")
	})
@AllArgsConstructor
@Data
@Builder
public class Transfer {

	@Column(nullable = false)
	private UUID id;
	
	@Column(nullable = false)
	private String senderIban;
	
	@Column(nullable = false)
	private String receiverIban;
	
	@Column(nullable = false, precision = 19, scale = 4)
	private BigDecimal amount;
	
	
	private TransferStatus status;
	
	private LocalDateTime createdAt;
	
	@Column(nullable = false, unique = true, updatable = false, length = 50)
    private String transferReferenceId;
	
	private String failureReason;
	
	@PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
	
	
}
