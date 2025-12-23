package com.bank.profile.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * Конфигурация Kafka для микросервиса profile.
 * Настраивает подключение к Kafka, создает топики и ObjectMapper для сериализации.
 */
@Configuration
public class KafkaConfig {

    @Value("${kafka.topics.service-events}")
    private String serviceEventsTopic;

    @Value("${kafka.topics.feign-events}")
    private String feignEventsTopic;

    @Bean
    public NewTopic serviceEventsTopic() {
        return TopicBuilder.name(serviceEventsTopic)
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic feignEventsTopic() {
        return TopicBuilder.name(feignEventsTopic)
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public ObjectMapper objectMapper() {
        final ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        return objectMapper;
    }
}
