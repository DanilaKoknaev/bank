package com.bank.profile.controller;

import com.bank.profile.dto.AccountDto;
import com.bank.profile.service.ProfileAccountDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;

/**
 * Контроллер для работы с деталями аккаунтов через Feign клиент
 */
@Tag(name = "Управление аккаунтами", description = "API для получения информации об аккаунтах пользователей")
@RestController
@RequiredArgsConstructor
@RequestMapping("/account")
public class AccountController {

    private final ProfileAccountDetailsService accountDetailsService;

    /**
     * Получить детали аккаунта по ID
     *
     * @param id идентификатор аккаунта
     * @return {@link ResponseEntity} с {@link AccountDto} или 404 если не найден
     */
    @Operation(
            summary = "Получить аккаунт по ID",
            description = "Возвращает детальную информацию об аккаунте пользователя по его уникальному идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Аккаунт найден и возвращен"),
            @ApiResponse(responseCode = "404", description = "Аккаунт с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/details/{id}")
    public ResponseEntity<AccountDto> getAccountById(
            @Parameter(description = "Уникальный идентификатор аккаунта", example = "12345")
            @PathVariable("id") Long id) {
        final Optional<AccountDto> account = accountDetailsService.getAccountDetailsById(id);
        return account.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Получить детали аккаунтов по списку ID
     *
     * @param ids список идентификаторов аккаунтов
     * @return {@link ResponseEntity} со списком {@link AccountDto}
     */
    @Operation(
            summary = "Получить аккаунты по списку ID",
            description = "Возвращает список аккаунтов по переданному списку идентификаторов"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список аккаунтов успешно возвращен"),
            @ApiResponse(responseCode = "400", description = "Неверный формат запроса или параметры"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/all")
    public ResponseEntity<List<AccountDto>> getAccountsByIds(
            @Parameter(description = "Список уникальных идентификаторов аккаунтов", example = "[12345, 67890]")
            @RequestParam("ids") List<Long> ids) {
        final List<AccountDto> accounts = accountDetailsService.getAccountDetailsByIds(ids);
        return ResponseEntity.ok(accounts);
    }
}
