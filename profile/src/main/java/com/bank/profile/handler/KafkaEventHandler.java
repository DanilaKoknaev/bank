package com.bank.profile.handler;

import com.bank.profile.dto.kafka.FeignCallEvent;
import com.bank.profile.dto.kafka.ServiceStartEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

/**
 * Обработчик событий Kafka для микросервиса profile.
 * Отправляет события о запуске сервиса и вызовах Feign клиентов в Kafka.
 */
@Slf4j
@RequiredArgsConstructor
@Component
public class KafkaEventHandler {

    private static final String SUCCESS_STATUS = "SUCCESS";
    private static final String ERROR_STATUS = "ERROR";
    private static final String SERVICE_STARTUP_TYPE = "SERVICE_STARTUP";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Value("${kafka.topics.service-events}")
    private String serviceEventsTopic;

    @Value("${kafka.topics.feign-events}")
    private String feignEventsTopic;

    public void sendServiceStartupEvent(String serviceName) {
        final ServiceStartEvent event = ServiceStartEvent.builder()
                .eventType(SERVICE_STARTUP_TYPE)
                .serviceName(serviceName)
                .timestamp(Instant.now())
                .status(SUCCESS_STATUS)
                .build();

        try {
            final String message = objectMapper.writeValueAsString(event);
            kafkaTemplate.send(serviceEventsTopic, serviceName, message);
            log.info("Отправлено событие запуска сервиса: {}", message);
        } catch (JsonProcessingException e) {
            log.error("Ошибка сериализации события запуска сервиса", e);
        }
    }

    public void sendFeignCallEvent(String methodName, String targetService, boolean success) {
        sendFeignCallEvent(methodName, targetService, success, null, null, null, null);
    }

    public void sendFeignCallEvent(String methodName, String targetService, boolean success,
                                   Object requestData, String errorMessage, Long durationMs, String cacheStatus) {
        final FeignCallEvent event = FeignCallEvent.builder()
                .clientName(targetService)
                .methodName(methodName)
                .requestData(requestData)
                .callTime(Instant.now())
                .status(success ? SUCCESS_STATUS : ERROR_STATUS)
                .errorMessage(errorMessage)
                .durationMs(durationMs)
                .cacheStatus(cacheStatus)
                .build();

        try {
            final String message = objectMapper.writeValueAsString(event);
            kafkaTemplate.send(feignEventsTopic, methodName, message);
            log.info("Отправлено событие вызова Feign: {}", message);
        } catch (JsonProcessingException e) {
            log.error("Ошибка сериализации события вызова Feign", e);
        }
    }
}
