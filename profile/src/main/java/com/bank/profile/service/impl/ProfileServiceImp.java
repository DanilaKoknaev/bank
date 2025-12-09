package com.bank.profile.service.impl;

import com.bank.profile.dto.AccountDto;
import com.bank.profile.dto.ProfileDto;
import com.bank.profile.entity.ProfileEntity;
import com.bank.profile.feign.AccountFeignClient;
import com.bank.profile.mapper.ProfileMapper;
import com.bank.profile.repository.ProfileRepository;
import com.bank.profile.service.ProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileServiceImp implements ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;
    private final AccountFeignClient accountFeignClient;

    @Override
    @Transactional
    // TODO тут вместо доработки текущего метода надо будет сделать новый отдельный сервис и
    //  в нем методы для получения данных. А тут вернуть все как было, т.к. твои сущности и ДТО не должны быть изменены
    public ProfileDto findById(Long id) {
        final ProfileEntity profileEntity = profileRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Profile not found by id: " + id));
        final ProfileDto profileDto = profileMapper.toDto(profileEntity);

        final Long accountId = profileEntity.getAccountId();

        if (accountId != null) {
            try {
                final AccountDto accountDto = accountFeignClient.getAccountById(accountId);
                profileDto.setAccount(accountDto);
            } catch (Exception e) {
                log.error("Error fetching account details for account ID: {}", accountId, e);
            }
        }
        return profileDto;
    }

    @Override
    @Transactional
    public List<ProfileDto> findAllById(List<Long> ids) {
        return profileRepository.findAllById(ids).stream()
                .map(profileMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ProfileDto save(ProfileDto profileDto) {
        final ProfileEntity profileEntity = profileMapper.toEntity(profileDto);
        profileRepository.save(profileEntity);
        return profileMapper.toDto(profileEntity);
    }

    @Override
    @Transactional
    public ProfileDto update(Long id, ProfileDto profileDto) {
        final ProfileEntity existingProfile = profileRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Profile not found for update by id: " + id));

        existingProfile.setPhoneNumber(profileDto.getPhoneNumber());
        existingProfile.setEmail(profileDto.getEmail());
        existingProfile.setNameOnCard(profileDto.getNameOnCard());
        existingProfile.setInn(profileDto.getInn());
        existingProfile.setSnils(profileDto.getSnils());
        existingProfile.setAccountId(profileDto.getAccount().getId());

        final ProfileEntity updatedProfile = profileRepository.save(existingProfile);
        return profileMapper.toDto(updatedProfile);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        profileRepository.deleteById(id);
    }
}