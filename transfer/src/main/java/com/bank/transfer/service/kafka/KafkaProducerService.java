package com.bank.transfer.service.kafka;

import com.bank.transfer.dto.kafka.StartEvent;
import com.bank.transfer.dto.kafka.FeignCallEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import org.springframework.util.concurrent.ListenableFuture;
import org.springframework.util.concurrent.ListenableFutureCallback;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private static final String SERVICE_LIFECYCLE_TOPIC = "service.lifecycle";
    private static final String FEIGN_CALLS_TOPIC = "feign.calls";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendEvent(final String topic, final Object event) {
        log.info("🔄 Отправка события в Kafka. Топик: {}, Событие: {}", topic, event.getClass().getSimpleName());

        try {
            final ListenableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topic, event);

            future.addCallback(new ListenableFutureCallback<SendResult<String, Object>>() {
                @Override
                public void onSuccess(final SendResult<String, Object> result) {
                    log.info("✅ УСПЕХ: Событие отправлено в топик: {}, offset: {}, partition: {}",
                            topic,
                            result.getRecordMetadata().offset(),
                            result.getRecordMetadata().partition());
                }

                @Override
                public void onFailure(final Throwable ex) {
                    log.error("❌ ОШИБКА: Не удалось отправить в топик: {}. Ошибка: {}", topic, ex.getMessage());
                }
            });

        } catch (Exception e) {
            log.error("❌ ИСКЛЮЧЕНИЕ при отправке в Kafka. Топик: {}", topic, e);
        }
    }

    public void sendServiceStartupEvent() {
        final StartEvent event = StartEvent.builder()
                .eventType("SERVICE_STARTUP")
                .serviceName("transfer-service")
                .timestamp(LocalDateTime.now())
                .status("SUCCESS")
                .payload("Transfer service started successfully")
                .build();

        sendEvent(SERVICE_LIFECYCLE_TOPIC, event);
        log.info("🚀 Событие о запуске сервиса отправлено в Kafka");
    }

    public void sendFeignCallEvent(final String clientName,
                                   final String methodName,
                                   final Object requestData,
                                   final String status,
                                   final String errorMessage,
                                   final Long durationMs) {
        final FeignCallEvent event = FeignCallEvent.builder()
                .clientName(clientName)
                .methodName(methodName)
                .requestData(requestData)
                .callTime(LocalDateTime.now())
                .status(status)
                .errorMessage(errorMessage)
                .durationMs(durationMs)
                .build();

        sendEvent(FEIGN_CALLS_TOPIC, event);
        log.info("📤 Событие вызова Feign отправлено: {}.{}, статус: {}", clientName, methodName, status);
    }

    public void sendFeignCallEvent(final String clientName,
                                   final String methodName,
                                   final Object requestData,
                                   final String status,
                                   final String cacheStatus,
                                   final Long durationMs,
                                   final String errorMessage) {
        final FeignCallEvent event = FeignCallEvent.builder()
                .clientName(clientName)
                .methodName(methodName)
                .requestData(requestData)
                .callTime(LocalDateTime.now())
                .status(status)
                .errorMessage(errorMessage)
                .durationMs(durationMs)
                .cacheStatus(cacheStatus)
                .build();

        sendEvent(FEIGN_CALLS_TOPIC, event);
        log.info("📤 Feign call event sent: {}.{}, status: {}, cache: {}",
                clientName, methodName, status, cacheStatus);
    }
}
