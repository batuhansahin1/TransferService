package com.walletProject.transferService.messaging.concretes;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.walletProject.transferService.business.rules.TransferBusinessRules;
import com.walletProject.transferService.messaging.events.TransferCompletedEvent;
import com.walletProject.transferService.messaging.events.TransferFailedEvent;
import com.walletProject.transferService.models.entities.Transfer;
import com.walletProject.transferService.models.enums.TransferStatus;
import com.walletProject.transferService.repository.TransferRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TransferResultListener {

	
	private final TransferRepository transferRepository;
	private final TransferBusinessRules transferBusinessRules;
	
	@RabbitListener(queues = "${rabbitmq.queue.transfer-completed}")
    public void handleTransferCompletedEvent(TransferCompletedEvent event) {
        System.out.println("Core Banking'den onay geldi! Ref: " + event.getTransferReferanceId());

        transferBusinessRules.isTransferReferanceExists(event.getTransferReferanceId());
        // Veritabanından transferi bul
        Transfer transfer = transferRepository.findByTransferReferenceId(event.getTransferReferanceId());
                //.orElseThrow(() -> new RuntimeException("Transfer bulunamadı: " + event.getTransferReferenceId()));

        // Statüyü güncelle ve kaydet
        transfer.setStatus(TransferStatus.COMPLETED); // Veya kendi yazdığın Enum (örn: TransferStatus.COMPLETED)
        transferRepository.save(transfer);

        System.out.println("Transfer statüsü başarıyla COMPLETED olarak güncellendi!");
    }
	
	@RabbitListener(queues = "${rabbitmq.queue.transfer-failed}")
    public void handleTransferFailedEvent(TransferFailedEvent event) {
        System.err.println("Core Banking'den HATA mesajı geldi! Ref: " + event.getTransferReferenceId());
        
        transferBusinessRules.isTransferReferanceExists(event.getTransferReferenceId());
        Transfer transfer = transferRepository.findByTransferReferenceId(event.getTransferReferenceId());
                //.orElseThrow(() -> new RuntimeException("Transfer bulunamadı: " + event.getTransferReferenceId()));

        // Statüyü ve Hata Sebebini güncelle
        transfer.setStatus(TransferStatus.FAILED); 
        transfer.setFailureReason(event.getErrorMessage()); // Tablondaki failure_reason alanı
        
        transferRepository.save(transfer);

        System.out.println("Transfer statüsü FAILED olarak güncellendi ve hata sebebi kaydedildi.");
    }
}
