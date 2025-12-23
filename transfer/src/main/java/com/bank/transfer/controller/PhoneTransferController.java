package com.bank.transfer.controller;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entity.PhoneTransferEntity;
import com.bank.transfer.service.PhoneTransferService;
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
 * Контроллер для {@link PhoneTransferDto}
 */
@Tag(
        name = "Управление переводами на телефоны",
        description = "API для работы с переводами средств на мобильные телефоны"
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/phone")
public class PhoneTransferController {

    private final PhoneTransferService service;

    @Operation(
            summary = "Получить несколько переводов на телефоны по ID",
            description = "Возвращает список переводов на мобильные телефоны по переданным идентификаторам"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Переводы на телефоны успешно найдены"),
            @ApiResponse(responseCode = "400", description = "Неверный формат запроса"),
            @ApiResponse(responseCode = "404", description = "Переводы не найдены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/all")
    public ResponseEntity<List<PhoneTransferDto>> readAll(
            @Parameter(
                    description = "Список идентификаторов переводов на телефоны",
                    example = "[20, 21, 22]",
                    required = true
            )
            @RequestParam List<Long> ids) {
        return ResponseEntity.ok(service.findAllById(ids));
    }

    @Operation(
            summary = "Получить перевод на телефон по ID",
            description = "Возвращает перевод на мобильный телефон по уникальному идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Перевод на телефон успешно найден"),
            @ApiResponse(responseCode = "404", description = "Перевод с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/{id}")
    public PhoneTransferDto read(
            @Parameter(
                    description = "Идентификатор перевода на телефон",
                    example = "20",
                    required = true
            )
            @PathVariable("id") Long id) {
        return service.findById(id);
    }

    @Operation(
            summary = "Создать новый перевод на телефон",
            description = "Создает запись о переводе средств на мобильный телефон"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Перевод на телефон успешно создан"),
            @ApiResponse(responseCode = "400", description = "Неверные данные перевода"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PostMapping("/create")
    public ResponseEntity<PhoneTransferDto> create(
            @Parameter(
                    description = "Данные для создания перевода на телефон",
                    required = true
            )
            @RequestBody PhoneTransferDto phoneTransfer) {
        return ResponseEntity.ok(service.save(phoneTransfer));
    }

    @Operation(
            summary = "Обновить существующий перевод на телефон",
            description = "Обновляет информацию о существующем переводе на мобильный телефон"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Перевод на телефон успешно обновлен"),
            @ApiResponse(responseCode = "400", description = "Неверные данные для обновления"),
            @ApiResponse(responseCode = "404", description = "Перевод с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<PhoneTransferDto> update(
            @Parameter(
                    description = "Идентификатор перевода на телефон для обновления",
                    example = "20",
                    required = true
            )
            @PathVariable("id") Long id,
            @Parameter(
                    description = "Обновленные данные перевода на телефон",
                    required = true
            )
            @RequestBody PhoneTransferDto phoneTransfer) {
        return ResponseEntity.ok(service.update(id, phoneTransfer));
    }
}
