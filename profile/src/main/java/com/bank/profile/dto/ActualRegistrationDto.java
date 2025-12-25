package com.bank.profile.dto;

import com.bank.profile.entity.ActualRegistrationEntity;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ДТО для сущности {@link ActualRegistrationEntity}
 */
@Schema(description = "Адрес актуальной регистрации")
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class ActualRegistrationDto implements Serializable {

    @Schema(description = "Уникальный идентификатор адреса", example = "101")
    private Long id;

    @Schema(description = "Страна", example = "Россия")
    private String country;

    @Schema(description = "Регион", example = "Московская область")
    private String region;

    @Schema(description = "Город", example = "Москва")
    private String city;

    @Schema(description = "Район", example = "Тверской")
    private String district;

    @Schema(description = "Населенный пункт", example = "Москва")
    private String locality;

    @Schema(description = "Улица", example = "Тверская")
    private String street;

    @Schema(description = "Номер дома", example = "10")
    private String houseNumber;

    @Schema(description = "Корпус", example = "А")
    private String houseBlock;

    @Schema(description = "Номер квартиры", example = "123")
    private String flatNumber;

    @Schema(description = "Почтовый индекс", example = "123456")
    private Long index;
}
