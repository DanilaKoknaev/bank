package com.bank.transfer.dto;

import com.bank.transfer.entity.AccountTransferEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * ДТО {@link AccountTransferEntity}
 */
@Schema(description = "Данные перевода между банковскими счетами")
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AccountTransferDto implements Serializable {

    @Schema(
            description = "Уникальный идентификатор перевода",
            example = "123",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    Long id;

    @Schema(
            description = "Номер банковского счета для перевода",
            example = "40817810099910004321",
            required = true
    )
    @NotNull(message = "Номер счета обязателен")
    @Digits(integer = 20, fraction = 0, message = "Номер счета должен содержать до 20 цифр")
    Long accountNumber;

    @Schema(
            description = "Сумма перевода",
            example = "1500.75",
            minimum = "0.01",
            maximum = "1000000",
            required = true
    )
    @NotNull(message = "Сумма перевода обязательна")
    @DecimalMin(value = "0.01", message = "Минимальная сумма перевода 0.01")
    @Digits(integer = 10, fraction = 2, message = "Сумма должна иметь до 10 целых цифр и 2 десятичных")
    BigDecimal amount;

    @Schema(
            description = "Назначение платежа",
            example = "Оплата услуг",
            maxLength = 255,
            required = true
    )
    @NotBlank(message = "Назначение платежа обязательно")
    @Size(max = 255, message = "Назначение платежа не должно превышать 255 символов")
    String purpose;

    @Schema(
            description = "Идентификатор деталей счета в профиль сервисе",
            example = "789",
            required = true
    )
    @NotNull(message = "Идентификатор деталей счета обязателен")
    @Positive(message = "Идентификатор деталей счета должен быть положительным числом")
    Long accountDetailsId;
}
