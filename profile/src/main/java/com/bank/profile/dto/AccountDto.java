package com.bank.profile.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto implements Serializable {
    private Long id;
    private Long passportId;
    private Long accountNumber;
    private Long bankDetailsId;
    private BigDecimal money;
    private Boolean negativeBalance;
    private Long profileId;
}
