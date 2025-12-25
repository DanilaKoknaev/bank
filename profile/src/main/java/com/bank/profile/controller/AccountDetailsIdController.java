package com.bank.profile.controller;

import com.bank.profile.dto.AccountDetailsIdDto;
import com.bank.profile.entity.AccountDetailsIdEntity;
import com.bank.profile.service.AccountDetailsIdService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;

/**
 * Контроллер для {@link AccountDetailsIdEntity}
 */
@Tag(name = "Управление ID деталями аккаунтов",
        description = "API для работы с техническими идентификаторами деталей аккаунтов")
@RestController
@RequiredArgsConstructor
@RequestMapping("/account/details")
public class AccountDetailsIdController {

    private final AccountDetailsIdService service;

    /**
     * @param id технический идентификатор {@link AccountDetailsIdEntity}
     * @return {@link ResponseEntity<AccountDetailsIdDto>}
     */
    @Operation(
            summary = "Получить ID детали аккаунта по ID",
            description = "Возвращает технический идентификатор детали аккаунта по его уникальному идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "ID детали аккаунта найден и возвращен"),
            @ApiResponse(responseCode = "404", description = "ID детали аккаунта с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/{id}")
    public ResponseEntity<AccountDetailsIdDto> read(
            @Parameter(description = "Уникальный идентификатор ID детали аккаунта", example = "12345")
            @PathVariable("id") Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    /**
     * @param accountDetailsId {@link AccountDetailsIdDto}
     * @return {@link ResponseEntity<AccountDetailsIdDto>}
     */
    @Operation(
            summary = "Создать новый ID детали аккаунта",
            description = "Создает новый технический идентификатор детали аккаунта"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "ID детали аккаунта успешно создан"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PostMapping("/create")
    public ResponseEntity<AccountDetailsIdDto> create(
            @Parameter(description = "Данные нового ID детали аккаунта")
            @RequestBody AccountDetailsIdDto accountDetailsId) {
        return ResponseEntity.ok(service.save(accountDetailsId));
    }

    /**
     * @param accountDetailsId {@link AccountDetailsIdDto}
     * @param id               технический идентификатор {@link AccountDetailsIdEntity}
     * @return {@link ResponseEntity<AccountDetailsIdDto>}
     */
    @Operation(
            summary = "Обновить ID детали аккаунта",
            description = "Обновляет существующий технический идентификатор детали аккаунта по ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "ID детали аккаунта успешно обновлен"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса"),
            @ApiResponse(responseCode = "404", description = "ID детали аккаунта с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<AccountDetailsIdDto> update(
            @Parameter(description = "Уникальный идентификатор ID детали аккаунта", example = "12345")
            @PathVariable Long id,
            @Parameter(description = "Обновленные данные ID детали аккаунта")
            @RequestBody AccountDetailsIdDto accountDetailsId) {
        return ResponseEntity.ok(service.update(id, accountDetailsId));
    }

    /**
     * @param ids лист технических идентификаторов {@link AccountDetailsIdEntity}
     * @return {@link ResponseEntity} с листом {@link List<AccountDetailsIdDto>}
     */
    @Operation(
            summary = "Получить список ID деталей аккаунтов",
            description = "Возвращает список технических идентификаторов деталей аккаунтов по переданному списку ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список ID деталей аккаунтов успешно возвращен"),
            @ApiResponse(responseCode = "400", description = "Неверный формат запроса или параметры"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("read/all")
    public ResponseEntity<List<AccountDetailsIdDto>> readAllById(
            @Parameter(description = "Список уникальных идентификаторов ID деталей аккаунтов",
                    example = "[12345, 67890]")
            @RequestParam List<Long> ids) {
        return ResponseEntity.ok(service.findAllById(ids));
    }
}
