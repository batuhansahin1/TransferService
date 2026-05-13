package com.walletProject.transferService.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.walletProject.transferService.models.entities.Transfer;


@Repository
public interface TransferRepository extends JpaRepository<Transfer, Integer> {

	public Transfer findByTransferReferenceId(String referanceId);
	public boolean existsBySenderIban(String ibanNumber);
	public boolean existsByReceiverIban(String ibanNumber);
	public boolean existsByTransferReferenceId(String transferReferanceId);
}
