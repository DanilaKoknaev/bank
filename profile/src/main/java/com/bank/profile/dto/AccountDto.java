package com.bank.profile.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
// TODO тебе надо полностью задублировать у себя AccountDetailsDto, сейчас у тебя она обрезанная
public class AccountDto implements Serializable {
    private Long id;
    private Long userId;
    private String accountNumber;
    private BigDecimal balance;
}
