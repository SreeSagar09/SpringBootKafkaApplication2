package com.app.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageConsumerServiceImpl implements KafkaMessageConsumerService {
	
	@KafkaListener(topics = "demo-topic", groupId = "demo-group")
	@Override
	public void getMessage(String message) {
		System.out.println(message);
	}

}
