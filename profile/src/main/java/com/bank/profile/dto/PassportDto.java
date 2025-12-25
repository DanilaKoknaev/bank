package com.bank.profile.dto;

import com.bank.profile.entity.PassportEntity;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ДТО для сущности {@link PassportEntity}
 */
@Schema(description = "Паспортные данные пользователя")
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class PassportDto implements Serializable {

    @Schema(description = "Уникальный идентификатор паспортных данных", example = "456")
    private Long id;

    @Schema(description = "Серия паспорта", example = "1234")
    private Integer series;

    @Schema(description = "Номер паспорта", example = "567890")
    private Long number;

    @Schema(description = "Фамилия", example = "Иванов")
    private String lastName;

    @Schema(description = "Имя", example = "Иван")
    private String firstName;

    @Schema(description = "Отчество", example = "Иванович")
    private String middleName;

    @Schema(description = "Пол", example = "MALE")
    private String gender;

    @Schema(description = "Дата рождения", example = "1990-01-01")
    private LocalDate birthDate;

    @Schema(description = "Место рождения", example = "г. Москва")
    private String birthPlace;

    @Schema(description = "Кем выдан паспорт", example = "ОВД по району Тверской")
    private String issuedBy;

    @Schema(description = "Дата выдачи", example = "2010-01-01")
    private LocalDate dateOfIssue;

    @Schema(description = "Код подразделения", example = "123-456")
    private Integer divisionCode;

    @Schema(description = "Дата окончания действия", example = "2030-01-01")
    private LocalDate expirationDate;

    @Schema(description = "Адрес регистрации")
    private RegistrationDto registration;
}
