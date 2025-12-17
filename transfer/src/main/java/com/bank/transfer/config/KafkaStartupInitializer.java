package com.bank.transfer.config;

import com.bank.transfer.service.kafka.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaStartupInitializer implements ApplicationRunner {

    private final KafkaProducerService kafkaProducerService;

    @Override
    public void run(ApplicationArguments args) {
        try {
            Thread.sleep(3000);
            kafkaProducerService.sendServiceStartupEvent();
            log.info("✅ Kafka события настроены");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("❌ Ошибка при отправке startup события", e);
        } catch (Exception e) {
            log.error("❌ Не удалось отправить событие в Kafka", e);
        }
    }
}
