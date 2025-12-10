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

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.DisplayName;

@ExtendWith(MockitoExtension.class)
class ProfileServiceTest {

    @Mock
    private ProfileRepository repository;

    @Mock
    private ProfileMapper mapper;

    @InjectMocks
    private ProfileServiceImp service;

    @Test
    @DisplayName("Поиск по id, успешно")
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
    @DisplayName("Поиск по несуществующему id, ошибка")
    void findById_shouldThrowEntityNotFoundException() {
        Long id = 1L;

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.findById(id));
    }

    @Test
    @DisplayName("Сохранение Profile, успешно")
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
    @DisplayName("Сохранение Profile, некорректный DTO, ошибка")
    void save_shouldThrowIllegalArgumentException_whenInputDtoIsInvalid() {
        ProfileDto inputDto = new ProfileDto();
        when(mapper.toEntity(inputDto)).thenThrow(new IllegalArgumentException());

        assertThrows(IllegalArgumentException.class, () -> service.save(inputDto));
    }

    @Test
    @DisplayName("Обновление Profile, успешно")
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
    @DisplayName("Обновление Profile, по несуществующему id, ошибка")
    void update_shouldThrowEntityNotFoundException() {
        Long id = 1L;
        ProfileDto inputDto = new ProfileDto();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.update(id, inputDto));
    }

    @Test
    @DisplayName("Поиск всех Profile по списку id, успешно")
    void findAllById_shouldReturnProfiles() {
        List<Long> ids = List.of(1L, 2L);
        ProfileEntity entity = new ProfileEntity();
        ProfileDto dto = new ProfileDto();
        List<ProfileEntity> entities = List.of(entity);
        List<ProfileDto> dtos = List.of(dto);

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDto(entity)).thenReturn(dto); // Мокаем toDto для каждого элемента

        List<ProfileDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }

    @Test
    @DisplayName("Поиск всех Profile по пустому списку id, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenIdsListIsEmpty() {
        List<Long> ids = List.of();
        when(repository.findAllById(ids)).thenReturn(List.of());

        List<ProfileDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Поиск всех Profile по списку id, некоторые не найдены, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenEntitiesNotFound() {
        List<Long> ids = List.of(1L, 2L);
        when(repository.findAllById(ids)).thenReturn(List.of());

        List<ProfileDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }
}
