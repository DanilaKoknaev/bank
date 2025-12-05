package com.bank.profile.service;

import com.bank.profile.dto.PassportDto;
import com.bank.profile.entity.PassportEntity;
import com.bank.profile.mapper.PassportMapper;
import com.bank.profile.repository.PassportRepository;
import com.bank.profile.service.impl.PassportServiceImp;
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
class PassportServiceTest {

    @Mock
    private PassportRepository repository;

    @Mock
    private PassportMapper mapper;

    @InjectMocks
    private PassportServiceImp service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void findById_shouldReturnPassport() {
        Long id = 1L;
        PassportEntity entity = new PassportEntity();
        PassportDto dto = new PassportDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        PassportDto result = service.findById(id);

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
    @DisplayName("Сохранение Passport, успешно")
    void save_shouldSavePassport() {
        PassportDto inputDto = new PassportDto();
        PassportEntity entity = new PassportEntity();
        PassportDto outputDto = new PassportDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        PassportDto result = service.save(inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    @DisplayName("Сохранение Passport, некорректный DTO, ошибка")
    void save_shouldThrowIllegalArgumentException_whenInputDtoIsInvalid() {
        PassportDto inputDto = new PassportDto();
        when(mapper.toEntity(inputDto)).thenThrow(new IllegalArgumentException());

        assertThrows(IllegalArgumentException.class, () -> service.save(inputDto));
    }

    @Test
    @DisplayName("Обновление Passport, успешно")
    void update_shouldUpdatePassport() {
        Long id = 1L;
        PassportDto inputDto = new PassportDto();
        PassportEntity existingEntity = new PassportEntity();
        PassportEntity updatedEntity = new PassportEntity();
        PassportDto outputDto = new PassportDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        PassportDto result = service.update(id, inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    @DisplayName("Обновление Passport, по несуществующему id, ошибка")
    void update_shouldThrowEntityNotFoundException() {
        Long id = 1L;
        PassportDto inputDto = new PassportDto();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.update(id, inputDto));
    }

    @Test
    @DisplayName("Поиск всех Passport по списку id, успешно")
    void findAllById_shouldReturnPassports() {
        List<Long> ids = List.of(1L, 2L);
        List<PassportEntity> entities = List.of(new PassportEntity());
        List<PassportDto> dtos = List.of(new PassportDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<PassportDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }

    @Test
    @DisplayName("Поиск всех Passport по пустому списку id, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenIdsListIsEmpty() {
        List<Long> ids = List.of();
        when(repository.findAllById(ids)).thenReturn(List.of());

        List<PassportDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Поиск всех Passport по списку id, некоторые не найдены, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenEntitiesNotFound() {
        List<Long> ids = List.of(1L, 2L);
        when(repository.findAllById(ids)).thenReturn(List.of());

        List<PassportDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }
}
