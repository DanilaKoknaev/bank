package com.bank.profile.controller;

import com.bank.profile.dto.AuditDto;
import com.bank.profile.entity.AuditEntity;
import com.bank.profile.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;

/**
 * Контроллер для {@link AuditEntity}
 */
@Tag(name = "Управление аудитом", description = "API для получения информации об аудите системы")
@RestController
@RequiredArgsConstructor
@RequestMapping("/audit")
public class AuditController {

    private final AuditService service;

    /**
     * @param id технический идентификатор {@link AuditEntity}
     * @return {@link ResponseEntity<AuditDto>}
     */
    @Operation(
            summary = "Получить запись аудита по ID",
            description = "Возвращает информацию об аудите по техническому идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Запись аудита найдена и возвращена"),
            @ApiResponse(responseCode = "404", description = "Запись аудита с указанным ID не найдена"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AuditDto> read(
            @Parameter(description = "Уникальный идентификатор записи аудита", example = "12345")
            @PathVariable("id") Long id) {
        return ResponseEntity.ok(service.findById(id));
    }
}
