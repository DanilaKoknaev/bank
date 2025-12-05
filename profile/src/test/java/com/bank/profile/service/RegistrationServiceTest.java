package com.bank.profile.service;

import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.entity.RegistrationEntity;
import com.bank.profile.mapper.RegistrationMapper;
import com.bank.profile.repository.RegistrationRepository;
import com.bank.profile.service.impl.RegistrationServiceImp;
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
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import org.junit.jupiter.api.DisplayName;

@ExtendWith(MockitoExtension.class)
class RegistrationServiceTest {

    @Mock
    private RegistrationRepository repository;

    @Mock
    private RegistrationMapper mapper;

    @InjectMocks
    private RegistrationServiceImp service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void findById_shouldReturnRegistration() {
        Long id = 1L;
        RegistrationEntity entity = new RegistrationEntity();
        RegistrationDto dto = new RegistrationDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        RegistrationDto result = service.findById(id);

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
    @DisplayName("Сохранение Registration, успешно")
    void save_shouldSaveRegistration() {
        RegistrationDto inputDto = new RegistrationDto();
        RegistrationEntity entity = new RegistrationEntity();
        RegistrationDto outputDto = new RegistrationDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        RegistrationDto result = service.save(inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    @DisplayName("Сохранение Registration, некорректный DTO, ошибка")
    void save_shouldThrowIllegalArgumentException_whenInputDtoIsInvalid() {
        RegistrationDto inputDto = new RegistrationDto();
        when(mapper.toEntity(inputDto)).thenThrow(new IllegalArgumentException());

        assertThrows(IllegalArgumentException.class, () -> service.save(inputDto));
    }

    @Test
    @DisplayName("Обновление Registration, успешно")
    void update_shouldUpdateRegistration() {
        Long id = 1L;
        RegistrationDto inputDto = new RegistrationDto();
        RegistrationEntity existingEntity = new RegistrationEntity();
        RegistrationEntity updatedEntity = new RegistrationEntity();
        RegistrationDto outputDto = new RegistrationDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        RegistrationDto result = service.update(id, inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    @DisplayName("Обновление Registration, по несуществующему id, ошибка")
    void update_shouldThrowEntityNotFoundException() {
        Long id = 1L;
        RegistrationDto inputDto = new RegistrationDto();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.update(id, inputDto));
    }

    @Test
    @DisplayName("Поиск всех Registrations по списку id, успешно")
    void findAllById_shouldReturnRegistrations() {
        List<Long> ids = List.of(1L, 2L);
        List<RegistrationEntity> entities = List.of(new RegistrationEntity());
        List<RegistrationDto> dtos = List.of(new RegistrationDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<RegistrationDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }

    @Test
    @DisplayName("Поиск всех Registrations по пустому списку id, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenIdsListIsEmpty() {
        List<Long> ids = List.of();
        when(repository.findAllById(ids)).thenReturn(List.of());

        List<RegistrationDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Поиск всех Registrations по списку id, некоторые не найдены, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenEntitiesNotFound() {
        List<Long> ids = List.of(1L, 2L);
        when(repository.findAllById(ids)).thenReturn(List.of());

        List<RegistrationDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }
}
