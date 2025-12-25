package com.bank.profile.dto;

import com.bank.profile.entity.AuditEntity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.sql.Timestamp;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO для {@link AuditEntity}
 */
@Schema(description = "Данные аудита системы")
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuditDto implements Serializable {

    @Schema(description = "Уникальный идентификатор записи аудита", example = "808")
    Long id;

    @Schema(description = "Тип сущности", example = "ProfileEntity")
    String entityType;

    @Schema(description = "Тип операции", example = "CREATE")
    String operationType;

    @Schema(description = "Кто создал запись", example = "system")
    String createdBy;

    @Schema(description = "Кто изменил запись", example = "user123")
    String modifiedBy;

    @Schema(description = "Дата создания", example = "2023-12-25T10:00:00")
    Timestamp createdAt;

    @Schema(description = "Дата изменения", example = "2023-12-25T11:00:00")
    Timestamp modifiedAt;

    @Schema(description = "Новые данные сущности в формате JSON", example = "{\"field\":\"new_value\"}")
    String newEntityJson;

    @Schema(description = "Старые данные сущности в формате JSON", example = "{\"field\":\"old_value\"}")
    String entityJson;
}
