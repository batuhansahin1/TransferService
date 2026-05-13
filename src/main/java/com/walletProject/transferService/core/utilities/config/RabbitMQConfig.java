package com.walletProject.transferService.core.utilities.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
	
	@Value("${rabbitmq.exchange.transfer}")
    private String transferExchange;

    @Value("${rabbitmq.queue.transfer-created}")
    private String transferCreatedQueue;

    @Value("${rabbitmq.routing.key.transfer-created}")
    private String transferCreatedRoutingKey;
    
    @Value("${rabbitmq.queue.transfer-completed}")
    private String transferCompletedQueue;

    @Value("${rabbitmq.routing.key.transfer-completed}")
    private String transferCompletedRoutingKey;

    
    @Value("${rabbitmq.queue.transfer-failed}")
    private String transferFailedQueue;

    @Value("${rabbitmq.routing.key.transfer-failed}")
    private String transferFailedRoutingKey;

    @Bean
    public Queue transferFailedQueue() {
        return new Queue(transferFailedQueue, true);
    }

    @Bean
    public Binding transferFailedBinding(Queue transferFailedQueue, TopicExchange transferExchange) {
        return BindingBuilder.bind(transferFailedQueue).to(transferExchange).with(transferFailedRoutingKey);
    }
    
	@Bean
	public MessageConverter jsonMessageConverter() {
		return new Jackson2JsonMessageConverter();
	}
	
	// 1. Santrali (Exchange) Tanımla
    @Bean
    public TopicExchange transferExchange() {
        return new TopicExchange(transferExchange);
    }

    // 2. Kuyruğu (Queue) Tanımla
    @Bean
    public Queue transferCreatedQueue() {
        return new Queue(transferCreatedQueue, true); // true = Sunucu kapansa bile kuyruk silinmez (Durable)
    }

    // 3. Kuyruğu ve Santrali Routing Key ile Birbirine Bağla
    @Bean
    public Binding transferCreatedBinding(Queue transferCreatedQueue, TopicExchange transferExchange) {
        return BindingBuilder
                .bind(transferCreatedQueue)
                .to(transferExchange)
                .with(transferCreatedRoutingKey);
    }
    @Bean
    public Queue transferCompletedQueue() {
        return new Queue(transferCompletedQueue, true);
    }

    @Bean
    public Binding transferCompletedBinding(Queue transferCompletedQueue, TopicExchange transferExchange) {
        return BindingBuilder.bind(transferCompletedQueue).to(transferExchange).with(transferCompletedRoutingKey);
    }
}
