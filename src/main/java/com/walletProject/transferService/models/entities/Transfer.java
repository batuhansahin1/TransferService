package com.walletProject.transferService.models.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.walletProject.transferService.models.enums.TransferStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "transfers", indexes = {
	    @Index(name = "idx_transfer_reference", columnList = "transferReferenceId")
	})
@AllArgsConstructor
@Data
@Builder
@NoArgsConstructor
public class Transfer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(nullable = false)
	private String senderIban;
	
	@Column(nullable = false)
	private String receiverIban;
	
	@Column(nullable = false, precision = 19, scale = 4)
	private BigDecimal amount;
	 
	@Enumerated(EnumType.STRING)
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
