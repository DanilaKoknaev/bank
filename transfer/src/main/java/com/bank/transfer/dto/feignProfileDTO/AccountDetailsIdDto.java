package com.bank.transfer.dto.feignProfileDTO;
//TODO лишние пустые строки


import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
//TODO лишняя пустая строка

@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class AccountDetailsIdDto implements Serializable {
    private Long id;
    private Long accountId;
    private ProfileDto profile;
}
