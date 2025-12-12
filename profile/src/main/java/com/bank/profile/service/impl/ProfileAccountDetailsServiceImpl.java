package com.bank.profile.service.impl;

import com.bank.profile.dto.AccountDto;
import com.bank.profile.feign.AccountFeignClient;
import com.bank.profile.service.ProfileAccountDetailsService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Реализация {@link ProfileAccountDetailsService},
 * использующая {@link AccountFeignClient} для взаимодействия.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProfileAccountDetailsServiceImpl implements ProfileAccountDetailsService {

    AccountFeignClient accountFeignClient;

    @Override
    // TODO не вижу контроллера нового, в котором используются эти методы и
    //  через который можно проверить работоспособность
    public Optional<AccountDto> getAccountDetailsById(Long accountId) {
        try {
            return Optional.ofNullable(accountFeignClient.getAccountById(accountId));
        } catch (Exception e) {
            log.error("Ошибка при получении деталей аккаунта с ID: {}", accountId, e);
            return Optional.empty();
        }
    }

    @Override
    public List<AccountDto> getAccountDetailsByIds(List<Long> accountIds) {
        try {
            return accountFeignClient.getAccountByIds(accountIds);
        } catch (Exception e) {
            log.error("Ошибка при получении деталей аккаунтов по ID: {}", accountIds, e);
            return List.of();
        }
    }
}

