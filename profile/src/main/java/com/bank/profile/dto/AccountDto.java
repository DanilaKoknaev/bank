package com.bank.profile.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ДТО для передачи данных аккаунта из микросервиса account
 */
@Schema(description = "Данные банковского счета")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto implements Serializable {

    @Schema(description = "Уникальный идентификатор счета", example = "404")
    private Long id;

    @Schema(description = "Идентификатор паспорта", example = "505")
    private Long passportId;

    @Schema(description = "Номер счета", example = "40817810099910004321")
    private Long accountNumber;

    @Schema(description = "Идентификатор банковских реквизитов", example = "606")
    private Long bankDetailsId;

    @Schema(description = "Баланс счета", example = "15000.50")
    private BigDecimal money;

    @Schema(description = "Признак отрицательного баланса", example = "false")
    private Boolean negativeBalance;

    @Schema(description = "Идентификатор профиля", example = "707")
    private Long profileId;
}
