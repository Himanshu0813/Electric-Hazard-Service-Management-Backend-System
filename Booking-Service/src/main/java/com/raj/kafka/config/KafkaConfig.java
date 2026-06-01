package com.raj.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import com.raj.kafka.kafkaTopics.KafkaTopics;

@Configuration
public class KafkaConfig {

    // =====================================================
    // BOOKING CREATED
    // Booking-Service -> Matching-Service
    // =====================================================

    @Bean
    public NewTopic bookingCreatedTopic() {

        return TopicBuilder
                .name(KafkaTopics.BOOKING_CREATED)
                .partitions(3)
                .replicas(1)
                .build();
    }

    // =====================================================
    // MATCH FOUND
    // Matching-Service -> Booking-Service
    // =====================================================

    @Bean
    public NewTopic matchFoundTopic() {

        return TopicBuilder
                .name(KafkaTopics.MATCH_FOUND)
                .partitions(3)
                .replicas(1)
                .build();
    }

    // =====================================================
    // WORK STARTED
    // Realtime-Service / Electrician App
    // =====================================================

    @Bean
    public NewTopic workStartedTopic() {

        return TopicBuilder
                .name(KafkaTopics.WORK_STARTED)
                .partitions(3)
                .replicas(1)
                .build();
    }

    // =====================================================
    // WORK COMPLETED
    // Realtime-Service / Electrician App
    // =====================================================

    @Bean
    public NewTopic workCompletedTopic() {

        return TopicBuilder
                .name(KafkaTopics.WORK_COMPLETED)
                .partitions(3)
                .replicas(1)
                .build();
    }
}