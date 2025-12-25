package com.bank.profile.controller;

import com.bank.profile.dto.ActualRegistrationDto;
import com.bank.profile.entity.ActualRegistrationEntity;
import com.bank.profile.service.ActualRegistrationService;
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
 * Контроллер для {@link ActualRegistrationEntity}
 */
@Tag(name = "Управление актуальной регистрацией",
        description = "API для работы с данными актуальной регистрации пользователей")
@RestController
@RequiredArgsConstructor
@RequestMapping("/actual/registration")
public class ActualRegistrationController {

    private final ActualRegistrationService service;

    /**
     * @param id технический идентификатор {@link ActualRegistrationEntity}
     * @return {@link ResponseEntity<ActualRegistrationDto>}
     */
    @Operation(
            summary = "Получить данные актуальной регистрации по ID",
            description = "Возвращает данные актуальной регистрации пользователя по техническому идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Данные актуальной регистрации найдены и возвращены"),
            @ApiResponse(responseCode = "404", description = "Данные актуальной регистрации с указанным ID не найдены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/{id}")
    public ResponseEntity<ActualRegistrationDto> read(
            @Parameter(description = "Уникальный идентификатор данных актуальной регистрации", example = "12345")
            @PathVariable("id") Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    /**
     * @param actualRegistration {@link ActualRegistrationDto}
     * @return {@link ResponseEntity<ActualRegistrationDto>}
     */
    @Operation(
            summary = "Создать данные актуальной регистрации",
            description = "Создает новые данные актуальной регистрации пользователя"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Данные актуальной регистрации успешно созданы"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PostMapping("/create")
    public ResponseEntity<ActualRegistrationDto> create(
            @Parameter(description = "Данные новой актуальной регистрации")
            @RequestBody ActualRegistrationDto actualRegistration) {
        return ResponseEntity.ok(service.save(actualRegistration));
    }

    /**
     * @param actualRegistration {@link ActualRegistrationDto}
     * @param id                 технический идентификатор {@link ActualRegistrationEntity}
     * @return {@link ResponseEntity<ActualRegistrationDto>}
     */
    @Operation(
            summary = "Обновить данные актуальной регистрации",
            description = "Обновляет существующие данные актуальной регистрации пользователя по ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Данные актуальной регистрации успешно обновлены"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса"),
            @ApiResponse(responseCode = "404", description = "Данные актуальной регистрации с указанным ID не найдены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<ActualRegistrationDto> update(
            @Parameter(description = "Уникальный идентификатор данных актуальной регистрации", example = "12345")
            @PathVariable Long id,
            @Parameter(description = "Обновленные данные актуальной регистрации")
            @RequestBody ActualRegistrationDto actualRegistration) {
        return ResponseEntity.ok(service.update(id, actualRegistration));
    }

    /**
     * @param ids лист технических идентификаторов {@link ActualRegistrationEntity}
     * @return {@link ResponseEntity} {@link List<ActualRegistrationDto>}
     */
    @Operation(
            summary = "Получить список данных актуальной регистрации",
            description = "Возвращает список данных актуальной регистрации по переданному" +
                    "списку технических идентификаторов"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Список данных актуальной регистрации успешно возвращен"),
            @ApiResponse(responseCode = "400",
                    description = "Неверный формат запроса или параметры"),
            @ApiResponse(responseCode = "500",
                    description = "Внутренняя ошибка сервера")
    })
    @GetMapping("read/all")
    public ResponseEntity<List<ActualRegistrationDto>> readAllById(
            @Parameter(description = "Список уникальных идентификаторов данных актуальной регистрации",
                    example = "[12345, 67890]")
            @RequestParam List<Long> ids) {
        return ResponseEntity.ok(service.findAllById(ids));
    }
}
