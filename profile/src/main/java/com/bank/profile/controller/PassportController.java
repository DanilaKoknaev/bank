package com.bank.profile.controller;

import com.bank.profile.dto.PassportDto;
import com.bank.profile.entity.PassportEntity;
import com.bank.profile.service.PassportService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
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
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;

/**
 * Контроллер для {@link PassportEntity}
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/passport")
@Tag(name = "Управление паспортными данными", description = "API для работы с паспортными данными пользователей")
public class PassportController {

    private final PassportService service;

    /**
     * @param id технический идентификатор {@link PassportEntity}
     * @return {@link ResponseEntity<PassportDto>}
     */
    @Operation(
            summary = "Получить паспортные данные по ID",
            description = "Возвращает паспортные данные пользователя по техническому идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Паспортные данные найдены и возвращены"),
            @ApiResponse(responseCode = "404", description = "Паспортные данные с указанным ID не найдены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/{id}")
    public ResponseEntity<PassportDto> read(
            @Parameter(description = "Уникальный идентификатор паспортных данных", example = "12345")
            @PathVariable("id") Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    /**
     * @param passport {@link PassportDto}
     * @return {@link ResponseEntity<PassportDto>}
     */
    @Operation(
            summary = "Создать паспортные данные",
            description = "Создает новые паспортные данные пользователя с валидацией"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Паспортные данные успешно созданы"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса или валидация не пройдена"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PostMapping("/create")
    public ResponseEntity<PassportDto> create(
            @Parameter(description = "Данные новых паспортных данных пользователя")
            @Validated @RequestBody PassportDto passport) {
        return ResponseEntity.ok(service.save(passport));
    }

    /**
     * @param passport {@link PassportDto}
     * @param id       технический идентификатор {@link PassportEntity}
     * @return {@link ResponseEntity<PassportDto>}
     */
    @Operation(
            summary = "Обновить паспортные данные",
            description = "Обновляет существующие паспортные данные пользователя по ID с валидацией"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Паспортные данные успешно обновлены"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса или валидация не пройдена"),
            @ApiResponse(responseCode = "404", description = "Паспортные данные с указанным ID не найдены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<PassportDto> update(
            @Parameter(description = "Уникальный идентификатор паспортных данных", example = "12345")
            @PathVariable Long id,
            @Parameter(description = "Обновленные паспортные данные пользователя")
            @Validated @RequestBody PassportDto passport) {
        return ResponseEntity.ok(service.update(id, passport));
    }

    /**
     * @param ids лист технических идентификаторов {@link PassportDto}
     * @return {@link ResponseEntity} {@link List<PassportDto>}
     */
    @Operation(
            summary = "Получить список паспортных данных",
            description = "Возвращает список паспортных данных по переданному списку технических идентификаторов"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список паспортных данных успешно возвращен"),
            @ApiResponse(responseCode = "400", description = "Неверный формат запроса или параметры"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("read/all")
    public ResponseEntity<List<PassportDto>> readAllById(
            @Parameter(description = "Список уникальных идентификаторов паспортных данных", example = "[12345, 67890]")
            @RequestParam List<Long> ids) {
        return ResponseEntity.ok(service.findAllById(ids));
    }
}
