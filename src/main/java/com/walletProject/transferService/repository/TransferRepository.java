package com.walletProject.transferService.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.walletProject.transferService.models.entities.Transfer;


public interface TransferRepository extends JpaRepository<Transfer, UUID> {

	public Transfer findByReferanceId(String referanceId);
	public boolean existsByIbanNumber(String ibanNumber);
}
