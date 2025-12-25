package com.bank.profile.dto;

import com.bank.profile.entity.ProfileEntity;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ДТО для сущности {@link ProfileEntity}
 */
@Schema(description = "Данные профиля пользователя")
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class ProfileDto implements Serializable {

    @Schema(description = "Уникальный идентификатор профиля", example = "123")
    private Long id;

    @Schema(description = "Номер телефона пользователя", example = "79001234567")
    private Long phoneNumber;

    @Schema(description = "Email пользователя", example = "user@example.com")
    private String email;

    @Schema(description = "Имя на банковской карте", example = "Иванов Иван")
    private String nameOnCard;

    @Schema(description = "ИНН пользователя", example = "123456789012")
    private Long inn;

    @Schema(description = "СНИЛС пользователя", example = "12345678901")
    private Long snils;

    @Schema(description = "Паспортные данные пользователя")
    private PassportDto passport;

    @Schema(description = "Данные актуальной регистрации")
    private ActualRegistrationDto actualRegistration;
}
