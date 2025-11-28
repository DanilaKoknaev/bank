package com.bank.profile.service;

import com.bank.profile.dto.ProfileDto;
import com.bank.profile.entity.ProfileEntity;
import com.bank.profile.mapper.ProfileMapper;
import com.bank.profile.repository.ProfileRepository;
import com.bank.profile.service.impl.ProfileServiceImp;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProfileServiceTest {

    @Mock
    private ProfileRepository repository;

    @Mock
    private ProfileMapper mapper;

    @InjectMocks
    private ProfileServiceImp service;

    @Test
    void findById_shouldReturnProfile() {
        Long id = 1L;
        ProfileEntity entity = new ProfileEntity();
        ProfileDto dto = new ProfileDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        ProfileDto result = service.findById(id);

        assertEquals(dto, result);
    }

    @Test
    void save_shouldSaveProfile() {
        ProfileDto inputDto = new ProfileDto();
        ProfileEntity entity = new ProfileEntity();
        ProfileDto outputDto = new ProfileDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        ProfileDto result = service.save(inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(entity);
    }

    @Test
    void update_shouldUpdateProfile() {
        Long id = 1L;
        ProfileDto inputDto = new ProfileDto();
        ProfileEntity existingEntity = new ProfileEntity();
        ProfileEntity updatedEntity = new ProfileEntity();
        ProfileDto outputDto = new ProfileDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        ProfileDto result = service.update(id, inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(updatedEntity);
    }

    @Test
    void findAllById_shouldReturnProfiles() {
        List<Long> ids = List.of(1L, 2L);
        List<ProfileEntity> entities = List.of(new ProfileEntity());
        List<ProfileDto> dtos = List.of(new ProfileDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<ProfileDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }
}