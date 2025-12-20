package com.bank.transfer.service.feingProfileService.impl;

import com.bank.transfer.dto.feignProfileDTO.AccountDetailsIdDto;
import com.bank.transfer.feignClient.ProfileClient;
import com.bank.transfer.service.feingProfileService.ProfileInfoService;
import com.bank.transfer.service.kafka.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileInfoServiceImpl implements ProfileInfoService {

    private static final String PROFILE_CLIENT = "ProfileClient";
    private static final String GET_BY_ID_METHOD = "getAccountDetailsById";
    private static final String GET_BATCH_METHOD = "getAccountDetailsBatch";
    private static final String STATUS_SUCCESS = "SUCCESS";
    private static final String STATUS_ERROR = "ERROR";
    // TODO этот статус не используется, можно удалить до востребованности
    private static final String STATUS_WARN = "WARN";
    private static final String CACHE_HIT = "CACHE_HIT";
    private static final String CACHE_MISS = "CACHE_MISS";
    private static final String CACHE_NULL = "CACHE_NULL";
    private static final String CACHE_EMPTY = "CACHE_EMPTY";
    private static final String PROFILE_CACHE_NAME = "profileCache";
    private static final String BATCH_PREFIX = "batch_";

    private final ProfileClient profileClient;
    private final KafkaProducerService kafkaProducerService;
    private final CacheManager cacheManager;

    @Override
    public AccountDetailsIdDto getAccountDetailsInfo(final Long id) {
        final LocalDateTime startTime = LocalDateTime.now();

        if (id == null) {
            handleNullId();
            return null;
        }

        String cacheStatus = CACHE_MISS;
        // TODO тут можно не инициализировать
        AccountDetailsIdDto result = null;

        try {
            result = getFromCache(id);
            if (result != null) {
                cacheStatus = CACHE_HIT;
                log.info("Cache HIT - Data retrieved from cache for ID: {}", id);
            }

            if (result == null) {
                log.info("Cache MISS - Fetching from Profile service for ID: {}", id);
                result = executeFeignCall(id);
                log.info("Successfully fetched data for ID: {}", id);
                saveToCache(id, result);
            }

            final long duration = calculateDuration(startTime);
            sendKafkaSuccessEvent(id, cacheStatus, duration);

            return result;

        } catch (Exception e) {
            final long duration = calculateDuration(startTime);
            handleSingleError(id, e, duration, cacheStatus);
            throw e;
        }
    }

    @Override
    public List<AccountDetailsIdDto> getAccountDetailsInfoBatch(final List<Long> ids) {
        final LocalDateTime startTime = LocalDateTime.now();

        if (ids == null || ids.isEmpty()) {
            handleEmptyIds();
            return Collections.emptyList();
        }

        String cacheStatus = CACHE_MISS;
        // TODO тут можно не инициализировать
        List<AccountDetailsIdDto> result = null;
        // TODO не используемая переменная
        final String cacheKey = BATCH_PREFIX + ids.hashCode();

        try {
            result = getBatchFromCache(ids);
            if (result != null) {
                cacheStatus = CACHE_HIT;
                log.info("Cache HIT - Batch data retrieved from cache for IDs: {}", ids);
            }

            if (result == null) {
                log.info("Cache MISS - Fetching batch from Profile service for IDs: {}", ids);
                result = executeBatchFeignCall(ids);
                log.info("Successfully fetched batch data for {} IDs", ids.size());
                saveBatchToCache(ids, result);
            }

            final long duration = calculateDuration(startTime);
            sendBatchKafkaSuccessEvent(ids, cacheStatus, duration);

            return result;

        } catch (Exception e) {
            final long duration = calculateDuration(startTime);
            handleBatchError(ids, e, duration, cacheStatus);
            throw e;
        }
    }

    private AccountDetailsIdDto getFromCache(final Long id) {
        try {
            final Cache cache = cacheManager.getCache(PROFILE_CACHE_NAME);
            if (cache != null) {
                final Cache.ValueWrapper cachedValue = cache.get(id);
                if (cachedValue != null) {
                    return (AccountDetailsIdDto) cachedValue.get();
                }
            }
        } catch (Exception e) {
            log.warn("Failed to get from cache for ID {}: {}", id, e.getMessage());
        }
        return null;
    }

    private List<AccountDetailsIdDto> getBatchFromCache(final List<Long> ids) {
        try {
            final Cache cache = cacheManager.getCache(PROFILE_CACHE_NAME);
            if (cache != null) {
                final String cacheKey = BATCH_PREFIX + ids.hashCode();
                final Cache.ValueWrapper cachedValue = cache.get(cacheKey);
                if (cachedValue != null) {
                    return (List<AccountDetailsIdDto>) cachedValue.get();
                }
            }
        } catch (Exception e) {
            log.warn("Failed to get batch from cache for IDs {}: {}", ids, e.getMessage());
        }
        return null;
    }

    private void saveToCache(final Long id, final AccountDetailsIdDto data) {
        try {
            final Cache cache = cacheManager.getCache(PROFILE_CACHE_NAME);
            if (cache != null && data != null) {
                cache.put(id, data);
                log.debug("Data saved to cache for ID: {}", id);
            }
        } catch (Exception e) {
            log.warn("Failed to save to cache for ID {}: {}", id, e.getMessage());
        }
    }

    private void saveBatchToCache(final List<Long> ids, final List<AccountDetailsIdDto> data) {
        try {
            final Cache cache = cacheManager.getCache(PROFILE_CACHE_NAME);
            if (cache != null && data != null) {
                final String cacheKey = BATCH_PREFIX + ids.hashCode();
                cache.put(cacheKey, data);
                log.debug("Batch data saved to cache for IDs: {}", ids);
            }
        } catch (Exception e) {
            log.warn("Failed to save batch to cache for IDs {}: {}", ids, e.getMessage());
        }
    }

    private AccountDetailsIdDto executeFeignCall(final Long id) {
        return profileClient.getAccountDetailsById(id);
    }

    private List<AccountDetailsIdDto> executeBatchFeignCall(final List<Long> ids) {
        return profileClient.getAccountDetailsBatch(ids);
    }

    private void handleNullId() {
        log.warn("Attempt to get AccountDetails with null ID");
        sendKafkaErrorEvent(null, CACHE_NULL, 0L, "Null ID requested");
    }

    private void handleEmptyIds() {
        log.warn("Attempt to get AccountDetails with empty ID list");
        sendBatchKafkaErrorEvent(
                Collections.singletonList("Empty IDs list"),
                CACHE_EMPTY,
                0L,
                "Empty or null IDs list"
        );
    }

    private void sendKafkaSuccessEvent(final Long id, final String cacheStatus, final long duration) {
        kafkaProducerService.sendFeignCallEvent(
                PROFILE_CLIENT,
                GET_BY_ID_METHOD,
                id,
                STATUS_SUCCESS,
                cacheStatus,
                duration,
                null
        );
        log.info("✅ Feign call completed in {} ms (cache: {})", duration, cacheStatus);
    }

    private void sendBatchKafkaSuccessEvent(final List<Long> ids, final String cacheStatus, final long duration) {
        kafkaProducerService.sendFeignCallEvent(
                PROFILE_CLIENT,
                GET_BATCH_METHOD,
                ids,
                STATUS_SUCCESS,
                cacheStatus,
                duration,
                null
        );
        log.info("✅ Batch feign call completed in {} ms (cache: {})", duration, cacheStatus);
    }

    private void handleSingleError(final Long id, final Exception e, final long duration, final String cacheStatus) {
        log.error("Error getting AccountDetails info for ID: {}", id, e);
        sendKafkaErrorEvent(id, cacheStatus, duration, e.getMessage());
    }

    private void handleBatchError(final List<Long> ids, final Exception e,
                                  final long duration, final String cacheStatus) {
        log.error("Error getting AccountDetails info for IDs: {}", ids, e);
        sendBatchKafkaErrorEvent(ids, cacheStatus, duration, e.getMessage());
    }

    private void sendKafkaErrorEvent(final Long id, final String cacheStatus,
                                     final long duration, final String errorMessage) {
        kafkaProducerService.sendFeignCallEvent(
                PROFILE_CLIENT,
                GET_BY_ID_METHOD,
                id,
                STATUS_ERROR,
                cacheStatus,
                duration,
                errorMessage
        );
        log.error("❌ Feign call failed in {} ms (cache: {})", duration, cacheStatus);
    }

    private void sendBatchKafkaErrorEvent(final Object requestData, final String cacheStatus,
                                          final long duration, final String errorMessage) {
        kafkaProducerService.sendFeignCallEvent(
                PROFILE_CLIENT,
                GET_BATCH_METHOD,
                requestData,
                STATUS_ERROR,
                cacheStatus,
                duration,
                errorMessage
        );
        log.error("❌ Batch feign call failed in {} ms (cache: {})", duration, cacheStatus);
    }

    private long calculateDuration(final LocalDateTime startTime) {
        return java.time.Duration.between(startTime, LocalDateTime.now()).toMillis();
    }
}
