package com.bank.profile.service;

import com.bank.profile.dto.AccountDto;

import java.util.List;
import java.util.Optional;

/**
 * Сервис для получения детальной информации об аккаунтах,
 * используя Feign клиент для взаимодействия с микросервисом ACCOUNT.
 */
public interface ProfileAccountDetailsService {

    /**
     * Получает AccountDto по идентификатору аккаунта.
     *
     * @param accountId Идентификатор аккаунта.
     * @return Optional, содержащий AccountDto, если найден, иначе пустой Optional.
     */
    Optional<AccountDto> getAccountDetailsById(Long accountId);

    /**
     * Получает список AccountDto по списку идентификаторов аккаунтов.
     *
     * @param accountIds Список идентификаторов аккаунтов.
     * @return Список AccountDto.
     */
    List<AccountDto> getAccountDetailsByIds(List<Long> accountIds);
}



