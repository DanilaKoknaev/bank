package com.bank.profile.controller;

import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.entity.RegistrationEntity;
import com.bank.profile.service.RegistrationService;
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
 * Контроллер для {@link RegistrationEntity}
 */
@Tag(name = "Управление данными регистрации", description = "API для работы с данными регистрации пользователей")
@RestController
@RequiredArgsConstructor
@RequestMapping("/registration")
public class RegistrationController {

    private final RegistrationService service;

    /**
     * @param id технический идентификатор {@link RegistrationEntity}
     * @return {@link ResponseEntity<RegistrationDto>}
     */
    @Operation(
            summary = "Получить данные регистрации по ID",
            description = "Возвращает данные регистрации пользователя по техническому идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Данные регистрации найдены и возвращены"),
            @ApiResponse(responseCode = "404", description = "Данные регистрации с указанным ID не найдены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/{id}")
    public ResponseEntity<RegistrationDto> read(
            @Parameter(description = "Уникальный идентификатор данных регистрации", example = "12345")
            @PathVariable("id") Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    /**
     * @param registration {@link RegistrationDto}
     * @return {@link ResponseEntity<RegistrationDto>}
     */
    @Operation(
            summary = "Создать данные регистрации",
            description = "Создает новые данные регистрации пользователя"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Данные регистрации успешно созданы"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PostMapping("/create")
    public ResponseEntity<RegistrationDto> create(
            @Parameter(description = "Данные новой регистрации пользователя")
            @RequestBody RegistrationDto registration) {
        return ResponseEntity.ok(service.save(registration));
    }

    /**
     * @param registration {@link RegistrationDto}
     * @param id           технический идентификатор {@link RegistrationEntity}
     * @return {@link ResponseEntity<RegistrationDto>}
     */
    @Operation(
            summary = "Обновить данные регистрации",
            description = "Обновляет существующие данные регистрации пользователя по ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Данные регистрации успешно обновлены"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса"),
            @ApiResponse(responseCode = "404", description = "Данные регистрации с указанным ID не найдены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<RegistrationDto> update(
            @Parameter(description = "Уникальный идентификатор данных регистрации", example = "12345")
            @PathVariable Long id,
            @Parameter(description = "Обновленные данные регистрации пользователя")
            @RequestBody RegistrationDto registration) {
        return ResponseEntity.ok(service.update(id, registration));
    }

    /**
     * @param ids лист технических идентификаторов {@link RegistrationEntity}
     * @return {@link ResponseEntity} {@link List<RegistrationDto>}
     */
    @Operation(
            summary = "Получить список данных регистрации",
            description = "Возвращает список данных регистрации по переданному списку технических идентификаторов"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список данных регистрации успешно возвращен"),
            @ApiResponse(responseCode = "400", description = "Неверный формат запроса или параметры"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("read/all")
    public ResponseEntity<List<RegistrationDto>> readAllById(
            @Parameter(description = "Список уникальных идентификаторов данных регистрации", example = "[12345, 67890]")
            @RequestParam List<Long> ids) {
        return ResponseEntity.ok(service.findAllById(ids));
    }
}
