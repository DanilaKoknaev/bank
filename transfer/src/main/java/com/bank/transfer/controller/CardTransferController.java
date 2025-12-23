package com.bank.transfer.controller;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.entity.CardTransferEntity;
import com.bank.transfer.service.CardTransferService;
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
 * Контроллер для {@link CardTransferDto}
 */
@Tag(
        name = "Управление переводами по картам",
        description = "API для работы с переводами средств по банковским картам"
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/card")
public class CardTransferController {

    private final CardTransferService service;

    @Operation(
            summary = "Получить несколько переводов по картам по ID",
            description = "Возвращает список переводов по картам по переданным идентификаторам"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Переводы по картам успешно найдены"),
            @ApiResponse(responseCode = "400", description = "Неверный формат запроса"),
            @ApiResponse(responseCode = "404", description = "Переводы не найдены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/all")
    public ResponseEntity<List<CardTransferDto>> readAll(
            @Parameter(
                    description = "Список идентификаторов переводов по картам",
                    example = "[10, 11, 12]",
                    required = true
            )
            @RequestParam List<Long> ids) {
        return ResponseEntity.ok(service.findAllById(ids));
    }

    @Operation(
            summary = "Получить перевод по карте по ID",
            description = "Возвращает перевод по банковской карте по уникальному идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Перевод по карте успешно найден"),
            @ApiResponse(responseCode = "404", description = "Перевод с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/{id}")
    public CardTransferDto read(
            @Parameter(
                    description = "Идентификатор перевода по карте",
                    example = "10",
                    required = true
            )
            @PathVariable("id") Long id) {
        return service.findById(id);
    }

    @Operation(
            summary = "Создать новый перевод по карте",
            description = "Создает запись о переводе средств по банковской карте"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Перевод по карте успешно создан"),
            @ApiResponse(responseCode = "400", description = "Неверные данные перевода"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PostMapping("/create")
    public ResponseEntity<CardTransferDto> create(
            @Parameter(
                    description = "Данные для создания перевода по карте",
                    required = true
            )
            @RequestBody CardTransferDto cardTransfer) {
        return ResponseEntity.ok(service.save(cardTransfer));
    }

    @Operation(
            summary = "Обновить существующий перевод по карте",
            description = "Обновляет информацию о существующем переводе по банковской карте"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Перевод по карте успешно обновлен"),
            @ApiResponse(responseCode = "400", description = "Неверные данные для обновления"),
            @ApiResponse(responseCode = "404", description = "Перевод с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<CardTransferDto> update(
            @Parameter(
                    description = "Идентификатор перевода по карте для обновления",
                    example = "10",
                    required = true
            )
            @PathVariable("id") Long id,
            @Parameter(
                    description = "Обновленные данные перевода по карте",
                    required = true
            )
            @RequestBody CardTransferDto cardTransfer) {
        return ResponseEntity.ok(service.update(id, cardTransfer));
    }
}
