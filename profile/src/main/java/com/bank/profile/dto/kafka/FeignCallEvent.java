package com.bank.profile.dto.kafka;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;

/**
 * ДТО события вызова Feign клиента для отправки в Kafka.
 * Содержит информацию о вызываемом сервисе, методе и результате выполнения.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeignCallEvent {
    private String clientName;
    private String methodName;
    private Object requestData;
    private Instant callTime;
    private String status;
    private String errorMessage;
    private Long durationMs;
    private String cacheStatus;
}
