package com.example.spring.kafka.kafka;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.spring.kafka.payload.User;

@Service
public class JsonKafkaConsumer {
	

	@Value("${spring.kafka.topic-json.name}")
	private String topicJsonName;
	
	private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(JsonKafkaConsumer.class);
	
	//here we cant add toipc value so we added the key 
	@KafkaListener(topics ="${spring.kafka.topic-json.name}", groupId ="${spring.kafka.consumer.group-id}")
	public void consume(User data) {
		logger.info(String.format("Message received -> %s", data.toString()));
	}
	
	
}
