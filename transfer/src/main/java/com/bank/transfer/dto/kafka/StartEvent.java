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
public class StartEvent {

    private String eventType;
    private String serviceName;
    private LocalDateTime timestamp;
    private Object payload;
    private String status;
}
