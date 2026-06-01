package com.raj.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import com.raj.kafka.kafkaTopics.KafkaTopics;

@Configuration
public class KafkaConfig {

    // =========================================
    // LOCATION UPDATE TOPIC
    // =========================================

    @Bean
    public NewTopic locationUpdateTopic() {

        return TopicBuilder
                .name(KafkaTopics.LOCATION_UPDATE)
                .partitions(3)
                .replicas(1)
                .build();
    }

    // =========================================
    // TRACKING STARTED TOPIC
    // =========================================

    @Bean
    public NewTopic trackingStartedTopic() {

        return TopicBuilder
                .name(KafkaTopics.TRACKING_STARTED)
                .partitions(3)
                .replicas(1)
                .build();
    }

    // =========================================
    // TRACKING STOPPED TOPIC
    // =========================================

    @Bean
    public NewTopic trackingStoppedTopic() {

        return TopicBuilder
                .name(KafkaTopics.TRACKING_STOPPED)
                .partitions(3)
                .replicas(1)
                .build();
    }
}