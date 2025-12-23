package com.bank.profile.service.impl;

import com.bank.profile.dto.AccountDto;
import com.bank.profile.feign.AccountFeignClient;
import com.bank.profile.handler.KafkaEventHandler;
import com.bank.profile.service.ProfileAccountDetailsService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Реализация {@link ProfileAccountDetailsService},
 * использующая {@link AccountFeignClient} для взаимодействия.
 */
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProfileAccountDetailsServiceImpl implements ProfileAccountDetailsService {

    private static final Logger LOG = LoggerFactory.getLogger(ProfileAccountDetailsServiceImpl.class);
    private static final String ACCOUNT_SERVICE = "account-service";
    private static final String GET_ACCOUNT_BY_ID = "getAccountById";
    private static final String GET_ACCOUNT_BY_IDS = "getAccountByIds";

    AccountFeignClient accountFeignClient;
    KafkaEventHandler kafkaEventHandler;

    @Override
    @Cacheable(value = "accountCache", key = "#id")
    public Optional<AccountDto> getAccountDetailsById(Long id) {
        LOG.info("Запрос данных аккаунта с ID: {}", id);

        try {
            final ResponseEntity<AccountDto> response = accountFeignClient.getAccountById(id);
            final AccountDto result = response.getBody();

            if (result != null) {
                LOG.info("Получены данные из account сервиса для ID: {}", id);
                kafkaEventHandler.sendFeignCallEvent(GET_ACCOUNT_BY_ID, ACCOUNT_SERVICE, true);
                return Optional.of(result);
            } else {
                LOG.warn("Account сервис вернул null для ID: {}", id);
                kafkaEventHandler.sendFeignCallEvent(GET_ACCOUNT_BY_ID, ACCOUNT_SERVICE, false);
                return Optional.empty();
            }
        } catch (Exception e) {
            LOG.error("Ошибка при получении деталей аккаунта с ID: {}", id, e);
            kafkaEventHandler.sendFeignCallEvent(GET_ACCOUNT_BY_ID, ACCOUNT_SERVICE, false);
            return Optional.empty();
        }
    }

    @Override
    @Cacheable(value = "accountCache", key = "#ids.toString()")
    public List<AccountDto> getAccountDetailsByIds(List<Long> ids) {
        LOG.info("Запрос данных аккаунтов с IDs: {}", ids);

        try {
            final ResponseEntity<List<AccountDto>> response = accountFeignClient.getAccountByIds(ids);
            final List<AccountDto> result = response.getBody() != null ? response.getBody() : List.of();
            LOG.info("Получены данные из account сервиса для IDs: {}", ids);
            kafkaEventHandler.sendFeignCallEvent(GET_ACCOUNT_BY_IDS, ACCOUNT_SERVICE, true);
            return result;
        } catch (Exception e) {
            LOG.error("Ошибка при получении деталей аккаунтов по IDs: {}", ids, e);
            kafkaEventHandler.sendFeignCallEvent(GET_ACCOUNT_BY_IDS, ACCOUNT_SERVICE, false);
            return List.of();
        }
    }
}
