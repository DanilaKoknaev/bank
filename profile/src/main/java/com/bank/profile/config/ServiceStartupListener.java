package com.bank.profile.config;

import com.bank.profile.handler.KafkaEventHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Слушатель события запуска приложения Spring Boot.
 * Отправляет событие о успешном запуске сервиса в Kafka при старте приложения.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ServiceStartupListener {

    private final KafkaEventHandler kafkaEventHandler;

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        log.info("Сервис profile успешно запущен");
        kafkaEventHandler.sendServiceStartupEvent("profile-service");
    }
}
