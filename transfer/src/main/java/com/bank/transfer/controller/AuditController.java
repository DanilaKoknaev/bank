package com.bank.transfer.controller;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.entity.AuditEntity;
import com.bank.transfer.service.AuditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер для {@link AuditEntity}
 */
@Tag(
        name = "Аудит операций",
        description = "API для получения аудиторских записей о выполненных операциях"
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/audit")
public class AuditController {

    private final AuditService service;

    @Operation(
            summary = "Получить аудиторскую запись по ID",
            description = "Возвращает детальную информацию об аудиторской записи по уникальному идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Аудиторская запись успешно найдена"),
            @ApiResponse(responseCode = "404", description = "Аудиторская запись с указанным ID не найдена"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/{id}")
    public AuditDto read(
            @Parameter(
                    description = "Идентификатор аудиторской записи",
                    example = "456",
                    required = true
            )
            @PathVariable("id") Long id) {
        return service.findById(id);
    }
}
