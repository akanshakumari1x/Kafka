package com.example.spring.kafka.kafka;

import org.slf4j.LoggerFactory;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
	

	private static final org.slf4j.Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);

	@KafkaListener(topics = "javatopic", groupId = "myGroup")
	public void consume(String message) {
		((org.slf4j.Logger) logger).info(String.format("Message received -> %s", message));
	}
	
	
}
