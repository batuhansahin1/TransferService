package com.walletProject.transferService.core.utilities.config;

import org.springframework.amqp.rabbit.config.ContainerCustomizer;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqObservationConfig {

	
	@Bean
	public ContainerCustomizer<SimpleMessageListenerContainer> containerCustomizer(){
		
		return container->container.setObservationEnabled(true);
	}
}
