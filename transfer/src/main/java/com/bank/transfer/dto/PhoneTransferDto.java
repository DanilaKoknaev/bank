package com.bank.transfer.dto;

import com.bank.transfer.entity.PhoneTransferEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * ДТО {@link PhoneTransferEntity}
 */
@Schema(description = "Данные перевода на мобильный телефон")
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PhoneTransferDto implements Serializable {

    @Schema(
            description = "Уникальный идентификатор перевода на телефон",
            example = "20",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    Long id;

    @Schema(
            description = "Номер мобильного телефона",
            example = "79161234567",
            required = true
    )
    @NotNull(message = "Номер телефона обязателен")
    @Digits(integer = 11, fraction = 0, message = "Номер телефона должен содержать 11 цифр")
    Long phoneNumber;

    @Schema(
            description = "Сумма перевода",
            example = "100.00",
            minimum = "10.00",
            maximum = "15000.00",
            required = true
    )
    @NotNull(message = "Сумма перевода обязательна")
    @DecimalMin(value = "10.00", message = "Минимальная сумма перевода 10.00")
    @DecimalMax(value = "15000.00", message = "Максимальная сумма перевода 15000.00")
    @Digits(integer = 5, fraction = 2, message = "Сумма должна иметь до 5 целых цифр и 2 десятичных")
    BigDecimal amount;

    @Schema(
            description = "Назначение платежа",
            example = "Пополнение телефона",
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
