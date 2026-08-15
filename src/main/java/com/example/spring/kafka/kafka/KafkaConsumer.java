package com.example.spring.kafka.kafka;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
	
	@Value("${spring.kafka.topic.name}")
	private String topicName;

	private static final org.slf4j.Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);

	@KafkaListener(topics ="${spring.kafka.topic.name}" , groupId = "${spring.kafka.consumer.group-id}")
	public void consume(String message) {
		((org.slf4j.Logger) logger).info(String.format("Message received -> %s", message));
	}
	
	
}
