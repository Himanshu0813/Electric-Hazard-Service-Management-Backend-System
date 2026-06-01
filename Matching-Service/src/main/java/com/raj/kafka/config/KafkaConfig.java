package com.raj.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import com.raj.kafka.KafkaTopics;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic bookingCreatedTopic() {

        return TopicBuilder
                .name(KafkaTopics.BOOKING_CREATED)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic matchFoundTopic() {

        return TopicBuilder
                .name(KafkaTopics.MATCH_FOUND)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic acceptedTopic() {

        return TopicBuilder
                .name(KafkaTopics.ASSIGNMENT_ACCEPTED)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic rejectedTopic() {

        return TopicBuilder
                .name(KafkaTopics.ASSIGNMENT_REJECTED)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic workStartedTopic() {

        return TopicBuilder
                .name(KafkaTopics.WORK_STARTED)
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