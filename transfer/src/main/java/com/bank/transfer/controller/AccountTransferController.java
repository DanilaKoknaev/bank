package com.bank.transfer.controller;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.entity.AccountTransferEntity;
import com.bank.transfer.service.AccountTransferService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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

/**
 * Контроллер для {@link AccountTransferDto}
 */
@Tag(
        name = "Управление переводами между счетами",
        description = "API для работы с переводами средств между банковскими счетами"
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/account")
public class AccountTransferController {

    private final AccountTransferService service;

    @Operation(
            summary = "Получить несколько переводов по ID",
            description = "Возвращает список переводов между счетами по переданным идентификаторам"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Переводы успешно найдены"),
            @ApiResponse(responseCode = "400", description = "Неверный формат запроса"),
            @ApiResponse(responseCode = "404", description = "Переводы не найдены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/all")
    public ResponseEntity<List<AccountTransferDto>> readAll(
            @Parameter(
                    description = "Список идентификаторов переводов",
                    example = "[1, 2, 3]",
                    required = true
            )
            @RequestParam List<Long> ids) {
        return ResponseEntity.ok(service.findAllById(ids));
    }

    @Operation(
            summary = "Получить перевод по ID",
            description = "Возвращает перевод между счетами по уникальному идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Перевод успешно найден"),
            @ApiResponse(responseCode = "404", description = "Перевод с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/{id}")
    public AccountTransferDto read(
            @Parameter(
                    description = "Идентификатор перевода",
                    example = "123",
                    required = true
            )
            @PathVariable("id") Long id) {
        return service.findById(id);
    }

    @Operation(
            summary = "Создать новый перевод между счетами",
            description = "Создает запись о переводе средств между банковскими счетами"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Перевод успешно создан"),
            @ApiResponse(responseCode = "400", description = "Неверные данные перевода"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PostMapping("/create")
    public ResponseEntity<AccountTransferDto> create(
            @Parameter(
                    description = "Данные для создания перевода",
                    required = true
            )
            @RequestBody AccountTransferDto accountTransfer) {
        return ResponseEntity.ok(service.save(accountTransfer));
    }

    @Operation(
            summary = "Обновить существующий перевод",
            description = "Обновляет информацию о существующем переводе между счетами"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Перевод успешно обновлен"),
            @ApiResponse(responseCode = "400", description = "Неверные данные для обновления"),
            @ApiResponse(responseCode = "404", description = "Перевод с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<AccountTransferDto> update(
            @Parameter(
                    description = "Идентификатор перевода для обновления",
                    example = "123",
                    required = true
            )
            @PathVariable("id") Long id,
            @Parameter(
                    description = "Обновленные данные перевода",
                    required = true
            )
            @RequestBody AccountTransferDto accountTransfer) {
        return ResponseEntity.ok(service.update(id, accountTransfer));
    }
}
