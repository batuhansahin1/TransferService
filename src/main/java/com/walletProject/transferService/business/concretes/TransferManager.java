package com.walletProject.transferService.business.concretes;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.walletProject.transferService.business.abstracts.TransferService;
import com.walletProject.transferService.business.requests.TransferRequest;
import com.walletProject.transferService.business.responses.TransferResponse;
import com.walletProject.transferService.core.utilities.client.BankingClient;
import com.walletProject.transferService.core.utilities.errors.InvalidIbanException;
import com.walletProject.transferService.messaging.abstracts.TransferEventPublisher;
import com.walletProject.transferService.models.entities.Transfer;
import com.walletProject.transferService.models.enums.TransferStatus;
import com.walletProject.transferService.repository.TransferRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Service
@RequiredArgsConstructor
@Slf4j
public class TransferManager implements TransferService {

	
	private final TransferRepository transferRepository;
    private final TransferEventPublisher eventPublisher; // Saga mimarisi için RabbitMQ tetikleyicisi
    private final BankingClient bankingClient;
    @Override
    @Transactional // Veritabanına kayıt başarısız olursa RabbitMQ'ya mesaj GİTMESİN diye kilitliyoruz.
    public TransferResponse initiateTransfer(TransferRequest request) {
        
    	
        log.info("Yeni transfer talebi alındı. Gönderen: {}, Alıcı: {}", 
                 request.getSenderIban(), request.getReceiverIban());
       boolean isReceiverValid=bankingClient.checkIbanExists(request.getReceiverIban());
       boolean isSenderValid=bankingClient.checkIbanExists(request.getSenderIban());
        System.out.println("receiver :"+isReceiverValid+"sender :"+isSenderValid);
       if(!isReceiverValid) {
    	   //parayı ana hesaba iade et ama burada zaten para transferi işlenmedi
    	   
    	   throw new InvalidIbanException("Receiver iban is not valid or does not exist");
    	   
       }
       if(!isSenderValid) {
    	   
    	   throw new InvalidIbanException("Sender iban is not valid or does not exist");
       }
        // 1. İş Mantığı Doğrulamaları (Business Validations)
        validateTransferRequest(request);

        // 2. Benzersiz ve güvenli Referans ID üretimi
        String referenceId = generateTransferReference();

        // 3. Veritabanı nesnesini oluştur ve PENDING (Bekliyor) olarak kaydet
        Transfer transfer = Transfer.builder()
                .transferReferenceId(referenceId)
                .senderIban(request.getSenderIban())
                .receiverIban(request.getReceiverIban())
                .amount(request.getAmount())
                .status(TransferStatus.PENDING)
                .build();

        transferRepository.save(transfer);
        log.info("Transfer referans numarası ile veritabanına PENDING olarak kaydedildi: {}", referenceId);

        // 4. Saga Pattern: Core Banking'e işlemesi için RabbitMQ üzerinden Event fırlat
        // Bu işlem asenkron çalışır, Transfer servisi cevabı beklemeden müşteriye döner.
        eventPublisher.publishTransferCreatedEvent(transfer);

        // 5. Müşteriye (Frontend'e) anında referans numarasını dön
        return TransferResponse.builder()
                .transferReferenceId(referenceId)
                .status(transfer.getStatus())
                .message("Transfer işleminiz sıraya alındı. Referans kodu ile takip edebilirsiniz.")
                .build();
    }

    // --- YARDIMCI METOTLAR (PRIVATE) ---

    private void validateTransferRequest(TransferRequest request) {
        // Kural 1: Gönderilen tutar sıfır veya negatif olamaz
        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            log.error("Geçersiz transfer tutarı: {}", request.getAmount());
            throw new IllegalArgumentException("Transfer miktarı sıfırdan büyük olmalıdır.");
        }

        // Kural 2: Kendi kendine para gönderemez böyle bir şey olmayacak çünkü
        if (request.getSenderIban().equals(request.getReceiverIban())) {
            log.error("Aynı hesaba transfer denemesi. Hesap ID: {}", request.getSenderIban());
            throw new IllegalArgumentException("Kendi hesabınıza transfer yapamazsınız.");
        }

        // Kural 3: Güvenlik Kontrolü (İsteği atan kişi hesaba sahip mi?)
        String loggedInUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        // İleride buraya CoreBanking'den veya Identity'den kullanıcının hesaba sahip olup olmadığını
        // kontrol eden bir ön doğrulama eklenebilir. Şimdilik logluyoruz.
        log.debug("İsteği atan kullanıcı: {}", loggedInUsername);
    }

    private String generateTransferReference() {
        // Örnek Çıktı: TRX-A7B8C9D0E1F2
        String uuidPart = UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
        return "TRX-" + uuidPart;
    }

	@Override
	public List<Transfer> getTransfersByEmail(String email) {
		
		
		
		return null;
	}
	
}
