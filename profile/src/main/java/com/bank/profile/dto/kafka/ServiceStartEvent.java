package com.bank.profile.dto.kafka;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;

/**
 * ДТО события запуска сервиса для отправки в Kafka.
 * Содержит информацию о типе события, имени сервиса и времени запуска.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceStartEvent {
    private String eventType;
    private String serviceName;
    private Instant timestamp;
    private Object payload;
    private String status;
}
