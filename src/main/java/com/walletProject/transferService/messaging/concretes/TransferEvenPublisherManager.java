package com.walletProject.transferService.messaging.concretes;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.walletProject.transferService.messaging.abstracts.TransferEventPublisher;
import com.walletProject.transferService.messaging.events.TransferCreatedEvent;
import com.walletProject.transferService.models.entities.Transfer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransferEvenPublisherManager implements TransferEventPublisher {
	
	private final RabbitTemplate rabbitTemplate;
	
	@Value("${rabbitmq.exchange.transfer}")
    private String transferExchange;

    // RabbitMQ Routing Key (Yönlendirme Anahtarı)
    // Örn: rabbitmq.routing.key.transfer-created=transfer.created.key
    @Value("${rabbitmq.routing.key.transfer-created}")
    private String transferCreatedRoutingKey;
	@Override
	public void publishTransferCreatedEvent(Transfer transfer) {
		// TODO Auto-generated method stub
		// 1. Entity'den Event nesnesine dönüşüm (Mapping)
        TransferCreatedEvent event = TransferCreatedEvent.builder()
                .transferReferenceId(transfer.getTransferReferenceId())
                .senderIban(transfer.getSenderIban())
                .receiverIban(transfer.getReceiverIban())
                .amount(transfer.getAmount())
                .build();

        log.info("RabbitMQ'ya Event fırlatılıyor... Referans ID: {}, Gönderen IBAN: {}", 
                 event.getTransferReferenceId(), event.getSenderIban());

        // 2. Mesajı RabbitMQ'ya gönder
        try {
            rabbitTemplate.convertAndSend(transferExchange, transferCreatedRoutingKey, event);
            log.info("Event başarıyla RabbitMQ'ya iletildi.");
            
        } catch (Exception e) {
            log.error("RabbitMQ'ya mesaj iletilirken kritik bir hata oluştu! Referans ID: {}. Hata: {}", 
                      event.getTransferReferenceId(), e.getMessage());
            // Saga mimarisinde burası patlarsa, işlemi geri almak veya Retry mekanizmaları 
            // çalıştırmak gerekebilir. Şimdilik hatayı fırlatıyoruz.
            throw new RuntimeException("Mesaj kuyruğa iletilemedi, işlem iptal edildi.");
        }
	}

}
