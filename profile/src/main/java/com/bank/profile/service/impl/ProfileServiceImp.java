package com.bank.profile.service.impl;

import com.bank.profile.dto.ProfileDto;
import com.bank.profile.entity.ProfileEntity;
import com.bank.profile.mapper.ProfileMapper;
import com.bank.profile.repository.ProfileRepository;
import com.bank.profile.service.ProfileService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Реализация для {@link ProfileService}
 */
@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProfileServiceImp implements ProfileService {
// TODO у тебя аннотация уже стоит, тут не нужно модификаторы
    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;

    /**
     * @param id технический идентификатор для {@link ProfileEntity}.
     * @return {@link ProfileDto}.
     */
    @Override
    // TODO на операции чтения транзакции никогда не вешаются. Нужно убрать
    @Transactional
    public ProfileDto findById(Long id) {
        final ProfileEntity profile = profileRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("profile с данным id не найден!")
        );
        return profileMapper.toDto(profile);
    }

    /**
     * @param profileDto {@link ProfileDto}.
     * @return {@link ProfileDto}.
     */
    @Override
    @Transactional
    public ProfileDto save(ProfileDto profileDto) {
        final ProfileEntity profileEntity = profileMapper.toEntity(profileDto);
        profileRepository.save(profileEntity);
        return profileMapper.toDto(profileEntity);
    }

    /**
     * @param id       технический идентификатор для {@link ProfileEntity}.
     * @param profileDto {@link ProfileDto}.
     * @return {@link ProfileDto}.
     */
    @Override
    @Transactional
    public ProfileDto update(Long id, ProfileDto profileDto) {
        final ProfileEntity profileEntityById = profileRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Обновление невозможно, profile не найден!")
        );
        final ProfileEntity updatedProfile = profileRepository.save(
                profileMapper.mergeToEntity(profileDto, profileEntityById)
        );
        return profileMapper.toDto(updatedProfile);
    }

    /**
     * @param ids список технических идентификаторов {@link ProfileEntity}.
     * @return {@link List<ProfileDto>}.
     */
    @Override
    public List<ProfileDto> findAllById(List<Long> ids) {
        return profileRepository.findAllById(ids).stream()
                .map(profileMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Удаляет профиль по его идентификатору.
     * @param id технический идентификатор для {@link ProfileEntity}.
     */
    @Override
    @Transactional
    public void delete(Long id) {
        profileRepository.deleteById(id);
    }
}
