package com.bank.transfer.dto;

import com.bank.transfer.entity.CardTransferEntity;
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
 * ДТО {@link CardTransferEntity}
 */
@Schema(description = "Данные перевода по банковской карте")
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CardTransferDto implements Serializable {

    @Schema(
            description = "Уникальный идентификатор перевода по карте",
            example = "10",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    Long id;

    @Schema(
            description = "Номер банковской карты",
            example = "5555555555554444",
            required = true
    )
    @NotNull(message = "Номер карты обязателен")
    @Digits(integer = 16, fraction = 0, message = "Номер карты должен содержать 16 цифр")
    Long cardNumber;

    @Schema(
            description = "Сумма перевода",
            example = "500.50",
            minimum = "1.00",
            maximum = "50000.00",
            required = true
    )
    @NotNull(message = "Сумма перевода обязательна")
    @DecimalMin(value = "1.00", message = "Минимальная сумма перевода 1.00")
    @Digits(integer = 6, fraction = 2, message = "Сумма должна иметь до 6 целых цифр и 2 десятичных")
    BigDecimal amount;

    @Schema(
            description = "Назначение платежа",
            example = "Пополнение карты",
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
