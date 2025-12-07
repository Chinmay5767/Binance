package com.example.Binance.Kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

	
	@Bean
	public NewTopic cryptoPriceTopic() {
		return TopicBuilder.name("crypto-price-topic").partitions(6).replicas(1).build();
	}
	
	@Bean
	public NewTopic PercentageChangeTopic() {
		return TopicBuilder.name("crypto-price-topic").partitions(6).replicas(1).build();
	}
}
