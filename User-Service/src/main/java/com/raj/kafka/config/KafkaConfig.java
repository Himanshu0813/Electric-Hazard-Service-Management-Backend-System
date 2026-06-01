package com.raj.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import com.raj.kafka.kafkaTopics.KafkaTopics;

@Configuration
public class KafkaConfig {

	//create topic automatically 
	@Bean
	public NewTopic userTopic() {
		return TopicBuilder
				    .name(KafkaTopics.USER_TOPIC)
				    .partitions(3)
				    .replicas(1)
				    .build();
	}
	
}
