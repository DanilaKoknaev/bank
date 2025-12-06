package com.bank.transfer.service.feingProfileService.impl;

import com.bank.transfer.dto.feignProfileDTO.AccountDetailsIdDto;
import com.bank.transfer.feignClient.ProfileClient;
import com.bank.transfer.service.feingProfileService.ProfileInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileInfoServiceImpl implements ProfileInfoService {

    private final ProfileClient profileClient;

    @Override
    public AccountDetailsIdDto getAccountDetailsInfo(Long id) {
        if (id == null) {
            log.warn("Attempt to get AccountDetails with null ID");
            return null;
        }

        try {
            log.info("Getting AccountDetails info for ID: {}", id);
            return profileClient.getAccountDetailsById(id);
        } catch (Exception e) {
            log.error("Error getting AccountDetails info for ID: {}", id, e);
            throw new RuntimeException("Не удалось получить информацию из микросервиса profile", e);
        }
    }

    @Override
    public List<AccountDetailsIdDto> getAccountDetailsInfoBatch(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            log.warn("Attempt to get AccountDetails with empty ID list");
            return Collections.emptyList();
        }

        try {
            log.info("Getting AccountDetails info for IDs: {}", ids);
            return profileClient.getAccountDetailsBatch(ids);
        } catch (Exception e) {
            log.error("Error getting AccountDetails info for IDs: {}", ids, e);
            throw new RuntimeException("Не удалось получить информацию из микросервиса profile по списку", e);
        }
    }
}
