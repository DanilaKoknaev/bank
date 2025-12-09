package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.LicenseDto;
import com.bank.publicinfo.entity.LicenseEntity;
import com.bank.publicinfo.mapper.LicenseMapper;
import com.bank.publicinfo.repository.LicenseRepository;
import com.bank.publicinfo.service.impl.LicenseServiceImpl;
import org.junit.jupiter.api.DisplayName;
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

@ExtendWith(MockitoExtension.class)
class LicenseServiceTest {

    @Mock
    private LicenseRepository repository;

    @Mock
    private LicenseMapper mapper;

    @InjectMocks
    private LicenseServiceImpl service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void findById_shouldReturnLicense() {
        Long id = 1L;
        LicenseEntity entity = new LicenseEntity();
        LicenseDto dto = new LicenseDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        LicenseDto result = service.findById(id);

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
    @DisplayName("Сохранение License, успешно")
    void create_shouldCreateLicense() {
        LicenseDto inputDto = new LicenseDto();
        LicenseEntity entity = new LicenseEntity();
        LicenseDto outputDto = new LicenseDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        LicenseDto result = service.create(inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("Сохранение License, некорректный DTO, ошибка")
    void create_shouldThrowIllegalArgumentException_whenInputDtoIsInvalid() {
        LicenseDto inputDto = new LicenseDto();

        when(mapper.toEntity(inputDto)).thenThrow(new IllegalArgumentException());

        assertThrows(IllegalArgumentException.class, () -> service.create(inputDto));
    }

    @Test
    @DisplayName("Обновление License, успешно")
    void update_shouldUpdateLicense() {
        Long id = 1L;
        LicenseDto inputDto = new LicenseDto();
        LicenseEntity existingEntity = new LicenseEntity();
        LicenseEntity updatedEntity = new LicenseEntity();
        LicenseDto outputDto = new LicenseDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        LicenseDto result = service.update(id, inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(updatedEntity);
    }

    @Test
    @DisplayName("Обновление License, по несуществующему id, ошибка")
    void update_shouldThrowEntityNotFoundException() {
        Long id = 1L;
        LicenseDto inputDto = new LicenseDto();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.update(id, inputDto));
    }

    @Test
    @DisplayName("Поиск всех License по списку id, успешно")
    void findAllById_shouldReturnLicenses() {
        List<Long> ids = List.of(1L, 2L);
        List<LicenseEntity> entities = List.of(new LicenseEntity());
        List<LicenseDto> dtos = List.of(new LicenseDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<LicenseDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }

    @Test
    @DisplayName("Поиск всех License по пустому списку id, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenIdsListIsEmpty() {
        List<Long> ids = List.of();

        when(repository.findAllById(ids)).thenReturn(List.of());

        List<LicenseDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Поиск всех License по списку id, некоторые не найдены, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenEntitiesNotFound() {
        List<Long> ids = List.of(1L, 2L);

        when(repository.findAllById(ids)).thenReturn(List.of());

        List<LicenseDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }
}