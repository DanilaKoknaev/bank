package com.bank.transfer.dto.kafka;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeignCallEvent {

    private String clientName;
    private String methodName;
    private Object requestData;
    private LocalDateTime callTime;
    private String status;
    private String errorMessage;
    private Long durationMs;
    private String cacheStatus;
}
