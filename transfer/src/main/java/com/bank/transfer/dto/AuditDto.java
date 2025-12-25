package com.bank.transfer.dto;

import com.bank.transfer.entity.AuditEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * DTO для {@link AuditEntity}
 */
@Schema(description = "Аудиторская запись об операциях в системе")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuditDto implements Serializable {

    @Schema(
            description = "Уникальный идентификатор аудиторской записи",
            example = "456",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    Long id;

    @Schema(
            description = "Тип сущности, над которой выполнена операция",
            example = "AccountTransferEntity"
    )
    String entityType;

    @Schema(
            description = "Тип выполненной операции",
            example = "CREATE, UPDATE, DELETE"
    )
    String operationType;

    @Schema(
            description = "Пользователь, создавший запись",
            example = "admin"
    )
    String createdBy;

    @Schema(
            description = "Пользователь, изменивший запись",
            example = "manager"
    )
    String modifiedBy;

    @Schema(
            description = "Дата и время создания записи",
            example = "2024-01-15T10:30:00.000Z"
    )
    Timestamp createdAt;

    @Schema(
            description = "Дата и время изменения записи",
            example = "2024-01-15T11:45:00.000Z"
    )
    Timestamp modifiedAt;

    @Schema(
            description = "JSON представление сущности после изменения",
            example = "{\"id\": 123, \"amount\": 1500.75}"
    )
    String newEntityJson;

    @Schema(
            description = "JSON представление сущности до изменения",
            example = "{\"id\": 123, \"amount\": 1000.00}"
    )
    String entityJson;
}
