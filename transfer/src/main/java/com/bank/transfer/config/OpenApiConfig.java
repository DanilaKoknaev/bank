package com.bank.transfer.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Value("${server.servlet.context-path:/api/transfer}")
    private String contextPath;

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Bank Transfer Service API")
                        .version("1.0.0")
                        .description("""
                            ## Микросервис для денежных переводов
                            
                            ### Основные возможности:
                            - Переводы между банковскими счетами
                            - Переводы по банковским картам  
                            - Переводы на мобильные телефоны
                            - Получение аудиторских записей
                            - Кэширование данных через профиль сервис
                            - Мониторинг через Kafka
                            
                            ### Технологии:
                            - Spring Boot 2.7
                            - PostgreSQL
                            - Kafka для мониторинга
                            - Feign Client для межсервисного взаимодействия
                            - Swagger/OpenAPI 3.0 для документации
                            """)
                        .contact(new Contact()
                                .name("Bank Development Team")
                                .email("dev@bank.com")
                                .url("https://bank.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8092" + contextPath)
                                .description("Локальный сервер разработки"),
                        new Server()
                                .url("https://api.bank.com/transfer")
                                .description("Продакшн сервер")
                ));
    }
}
