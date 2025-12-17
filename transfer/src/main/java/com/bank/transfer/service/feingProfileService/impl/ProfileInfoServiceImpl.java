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
    private static final String STATUS_WARN = "WARN";
    private static final String CACHE_HIT = "CACHE_HIT";
    private static final String CACHE_MISS = "CACHE_MISS";
    private static final String CACHE_NULL = "CACHE_NULL";
    private static final String CACHE_EMPTY = "CACHE_EMPTY";
    private static final String CACHE_NOT_FOUND = "CACHE_NOT_FOUND";

    private final ProfileClient profileClient;
    private final KafkaProducerService kafkaProducerService;
    private final CacheManager cacheManager;

    @Override
    public AccountDetailsIdDto getAccountDetailsInfo(Long id) {
        final LocalDateTime startTime = LocalDateTime.now();

        if (id == null) {
            handleNullId();
            return null;
        }

        String cacheStatus = CACHE_MISS;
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

            long duration = calculateDuration(startTime);
            sendKafkaSuccessEvent(id, cacheStatus, duration);
            return result;

        } catch (Exception e) {
            long duration = calculateDuration(startTime);
            handleSingleError(id, e, duration, cacheStatus);
            throw e;
        }
    }

    @Override
    public List<AccountDetailsIdDto> getAccountDetailsInfoBatch(List<Long> ids) {
        final LocalDateTime startTime = LocalDateTime.now();

        if (ids == null || ids.isEmpty()) {
            handleEmptyIds();
            return Collections.emptyList();
        }

        String cacheStatus = CACHE_MISS;
        List<AccountDetailsIdDto> result = null;
        String cacheKey = "batch_" + ids.hashCode();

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

            long duration = calculateDuration(startTime);
            sendBatchKafkaSuccessEvent(ids, cacheStatus, duration);

            return result;

        } catch (Exception e) {
            long duration = calculateDuration(startTime);
            handleBatchError(ids, e, duration, cacheStatus);
            throw e;
        }
    }

    private AccountDetailsIdDto getFromCache(Long id) {
        try {
            Cache cache = cacheManager.getCache("profileCache");
            if (cache != null) {
                Cache.ValueWrapper cachedValue = cache.get(id);
                if (cachedValue != null) {
                    return (AccountDetailsIdDto) cachedValue.get();
                }
            }
        } catch (Exception e) {
            log.warn("Failed to get from cache for ID {}: {}", id, e.getMessage());
        }
        return null;
    }

    private List<AccountDetailsIdDto> getBatchFromCache(List<Long> ids) {
        try {
            Cache cache = cacheManager.getCache("profileCache");
            if (cache != null) {
                String cacheKey = "batch_" + ids.hashCode();
                Cache.ValueWrapper cachedValue = cache.get(cacheKey);
                if (cachedValue != null) {
                    return (List<AccountDetailsIdDto>) cachedValue.get();
                }
            }
        } catch (Exception e) {
            log.warn("Failed to get batch from cache for IDs {}: {}", ids, e.getMessage());
        }
        return null;
    }

    private void saveToCache(Long id, AccountDetailsIdDto data) {
        try {
            Cache cache = cacheManager.getCache("profileCache");
            if (cache != null && data != null) {
                cache.put(id, data);
                log.debug("Data saved to cache for ID: {}", id);
            }
        } catch (Exception e) {
            log.warn("Failed to save to cache for ID {}: {}", id, e.getMessage());
        }
    }

    private void saveBatchToCache(List<Long> ids, List<AccountDetailsIdDto> data) {
        try {
            Cache cache = cacheManager.getCache("profileCache");
            if (cache != null && data != null) {
                String cacheKey = "batch_" + ids.hashCode();
                cache.put(cacheKey, data);
                log.debug("Batch data saved to cache for IDs: {}", ids);
            }
        } catch (Exception e) {
            log.warn("Failed to save batch to cache for IDs {}: {}", ids, e.getMessage());
        }
    }

    private AccountDetailsIdDto executeFeignCall(Long id) {
        return profileClient.getAccountDetailsById(id);
    }

    private List<AccountDetailsIdDto> executeBatchFeignCall(List<Long> ids) {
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

    private void sendKafkaSuccessEvent(Long id, String cacheStatus, long duration) {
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

    private void sendBatchKafkaSuccessEvent(List<Long> ids, String cacheStatus, long duration) {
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

    private void handleSingleError(Long id, Exception e, long duration, String cacheStatus) {
        log.error("Error getting AccountDetails info for ID: {}", id, e);
        sendKafkaErrorEvent(id, cacheStatus, duration, e.getMessage());
    }

    private void handleBatchError(List<Long> ids, Exception e, long duration, String cacheStatus) {
        log.error("Error getting AccountDetails info for IDs: {}", ids, e);
        sendBatchKafkaErrorEvent(ids, cacheStatus, duration, e.getMessage());
    }

    private void sendKafkaErrorEvent(Long id, String cacheStatus, long duration, String errorMessage) {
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

    private void sendBatchKafkaErrorEvent(Object requestData, String cacheStatus,
                                          long duration, String errorMessage) {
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

    private long calculateDuration(LocalDateTime startTime) {
        return java.time.Duration.between(startTime, LocalDateTime.now()).toMillis();
    }
}
