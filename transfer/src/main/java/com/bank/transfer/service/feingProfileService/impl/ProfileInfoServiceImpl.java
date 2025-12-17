package com.bank.transfer.service.feingProfileService.impl;

import com.bank.transfer.dto.feignProfileDTO.AccountDetailsIdDto;
import com.bank.transfer.feignClient.ProfileClient;
import com.bank.transfer.service.feingProfileService.ProfileInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileInfoServiceImpl implements ProfileInfoService {

    private final ProfileClient profileClient;

    @Override
    @Cacheable(value = "profileCache", key = "#id")
    public AccountDetailsIdDto getAccountDetailsInfo(Long id) {
        if (id == null) {
            log.warn("Attempt to get AccountDetails with null ID");
            return null;
        }

        try {
            log.info("Cache MISS - Fetching from Profile service for ID: {}", id);
            final AccountDetailsIdDto result = profileClient.getAccountDetailsById(id);
            log.info("Successfully fetched data for ID: {}", id);
            return result;
        } catch (Exception e) {
            log.error("Error getting AccountDetails info for ID: {}", id, e);
            throw new RuntimeException("Не удалось получить информацию из микросервиса profile для ID", e);
        }
    }

    @Override
    @Cacheable(value = "profileCache", key = "'batch_' + #ids.hashCode()")
    public List<AccountDetailsIdDto> getAccountDetailsInfoBatch(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            log.warn("Attempt to get AccountDetails with empty ID list");
            return Collections.emptyList();
        }

        try {
            log.info("Cache MISS - Fetching batch from Profile service for IDs: {}", ids);
            final List<AccountDetailsIdDto> result = profileClient.getAccountDetailsBatch(ids);
            log.info("Successfully fetched batch data for {} IDs", ids.size());
            return result;
        } catch (Exception e) {
            log.error("Error getting AccountDetails info for IDs: {}", ids, e);
            throw new RuntimeException("Не удалось получить информацию из микросервиса profile для IDs", e);
        }
    }
}
