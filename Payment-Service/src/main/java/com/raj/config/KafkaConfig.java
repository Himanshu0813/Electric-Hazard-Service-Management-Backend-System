package com.raj.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import com.raj.kafka.kafkaTopics.KafkaTopics;

@Configuration
public class KafkaConfig {

    // =========================
    // PAYMENT REQUESTED
    // =========================
    @Bean
    public NewTopic paymentRequestedTopic() {

        return TopicBuilder
                .name(KafkaTopics.PAYMENT_REQUESTED)
                .partitions(3)
                .replicas(1)
                .build();
    }

    // =========================
    // PAYMENT SUCCESS
    // =========================
    @Bean
    public NewTopic paymentSuccessTopic() {

        return TopicBuilder
                .name(KafkaTopics.PAYMENT_SUCCESS)
                .partitions(3)
                .replicas(1)
                .build();
    }

    // =========================
    // PAYMENT FAILED
    // =========================
    @Bean
    public NewTopic paymentFailedTopic() {

        return TopicBuilder
                .name(KafkaTopics.PAYMENT_FAILED)
                .partitions(3)
                .replicas(1)
                .build();
    }

    // =========================
    // PAYMENT REFUND
    // =========================
    @Bean
    public NewTopic paymentRefundTopic() {

        return TopicBuilder
                .name(KafkaTopics.PAYMENT_REFUND)
                .partitions(3)
                .replicas(1)
                .build();
    }
    
    @Bean
    public NewTopic workCompletedTopic() {

        return TopicBuilder
                .name(KafkaTopics.WORK_COMPLETED)
                .partitions(3)
                .replicas(1)
                .build();
    }

}