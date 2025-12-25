package com.bank.profile.controller;

import com.bank.profile.dto.ProfileDto;
import com.bank.profile.entity.ProfileEntity;
import com.bank.profile.service.ProfileService;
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
 * Контроллер для {@link ProfileEntity}
 */
@Tag(name = "Управление профилями пользователей",
        description = "API для работы с профилями пользователей в банковской системе")
@RestController
@RequiredArgsConstructor
@RequestMapping("/profile")
public class ProfileController {

    private final ProfileService service;

    /**
     * @param id технический идентификатор {@link ProfileEntity}
     * @return {@link ResponseEntity<ProfileDto>}
     */
    @Operation(
            summary = "Получить профиль пользователя по ID",
            description = "Возвращает полную информацию о профиле пользователя по его техническому идентификатору"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Профиль пользователя найден и возвращен"),
            @ApiResponse(responseCode = "404", description = "Профиль пользователя с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/read/{id}")
    public ResponseEntity<ProfileDto> read(
            @Parameter(description = "Уникальный идентификатор профиля пользователя", example = "12345")
            @PathVariable("id") Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    /**
     * @param profile {@link ProfileDto}
     * @return {@link ResponseEntity<ProfileDto>}
     */
    @Operation(
            summary = "Создать новый профиль пользователя",
            description = "Создает новый профиль пользователя в системе"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Профиль пользователя успешно создан"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PostMapping("/create")
    public ResponseEntity<ProfileDto> create(
            @Parameter(description = "Данные нового профиля пользователя")
            @RequestBody ProfileDto profile) {
        return ResponseEntity.ok(service.save(profile));
    }

    /**
     * @param profile {@link ProfileDto}
     * @param id      технический идентификатор {@link ProfileEntity}
     * @return {@link ResponseEntity<ProfileDto>}
     */
    @Operation(
            summary = "Обновить профиль пользователя",
            description = "Обновляет существующий профиль пользователя по его ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Профиль пользователя успешно обновлен"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса"),
            @ApiResponse(responseCode = "404", description = "Профиль пользователя с указанным ID не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<ProfileDto> update(
            @Parameter(description = "Уникальный идентификатор профиля пользователя", example = "12345")
            @PathVariable Long id,
            @Parameter(description = "Обновленные данные профиля пользователя")
            @RequestBody ProfileDto profile) {
        return ResponseEntity.ok(service.update(id, profile));
    }

    /**
     * @param ids лист технических идентификаторов {@link ProfileEntity}
     * @return {@link ResponseEntity} {@link List<ProfileDto>}
     */
    @Operation(
            summary = "Получить список профилей пользователей",
            description = "Возвращает список профилей пользователей по переданному списку технических идентификаторов"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список профилей пользователей успешно возвращен"),
            @ApiResponse(responseCode = "400", description = "Неверный формат запроса или параметры"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("read/all")
    public ResponseEntity<List<ProfileDto>> readAllById(
            @Parameter(description = "Список уникальных идентификаторов профилей пользователей",
                    example = "[12345, 67890]")
            @RequestParam List<Long> ids) {
        return ResponseEntity.ok(service.findAllById(ids));
    }
}
