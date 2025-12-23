package com.bank.transfer.config;

import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Конфигурация для предоставления информации в actuator endpoint /actuator/info.
 * Обогащает actuator информацией о микросервисе transfer.
 */
@Configuration
public class ActuatorInfoConfig {

    private static final String APPLICATION_NAME = "Transfer Service";
    private static final String ARTIFACT_ID = "transfer";
    private static final String APPLICATION_VERSION = "1.0.0";
    private static final String CONTEXT_PATH = "/api/transfer";
    private static final LocalDateTime START_TIME;

    static {
        START_TIME = LocalDateTime.now();
    }

    /**
     * Bean для предоставления информации о микросервисе в actuator.
     * Возвращает contributor, который добавляет детали о микросервисе в /actuator/info endpoint.
     *
     * @return InfoContributor с информацией о микросервисе
     */
    @Bean
    public InfoContributor transferInfoContributor() {
        return info -> {
            info.withDetail("Название", APPLICATION_NAME);
            info.withDetail("artifactId", ARTIFACT_ID);
            info.withDetail("Время запуска", START_TIME.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            info.withDetail("Версия приложения", APPLICATION_VERSION);
            info.withDetail("Context path", CONTEXT_PATH);
        };
    }
}
