package com.bank.profile.dto;

import com.bank.profile.entity.AccountDetailsIdEntity;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ДТО для сущности {@link AccountDetailsIdEntity}
 */
@Schema(description = "Идентификатор деталей банковского счета")
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class AccountDetailsIdDto implements Serializable {

    @Schema(description = "Уникальный идентификатор", example = "202")
    private Long id;

    @Schema(description = "Идентификатор банковского счета", example = "303")
    private Long accountId;

    @Schema(description = "Профиль пользователя")
    private ProfileDto profile;
}
