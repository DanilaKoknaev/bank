package com.bank.transfer.service.feingProfileService;

import com.bank.transfer.dto.feignProfileDTO.AccountDetailsIdDto;

import java.util.List;

/**
 * Сервис для работы с данными из микросервиса profile
 */
public interface ProfileInfoService {

    /**
     * Получить информацию об AccountDetails по ID
     */
    AccountDetailsIdDto getAccountDetailsInfo(Long id);

    /**
     * Получить информацию об AccountDetails по списку ID
     */
    List<AccountDetailsIdDto> getAccountDetailsInfoBatch(List<Long> ids);
}
