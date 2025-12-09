package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.AtmDto;
import com.bank.publicinfo.entity.AtmEntity;
import com.bank.publicinfo.mapper.AtmMapper;
import com.bank.publicinfo.repository.AtmRepository;
import com.bank.publicinfo.service.impl.AtmServiceImpl;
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
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AtmServiceTest {

    @Mock
    private AtmRepository repository;

    @Mock
    private AtmMapper mapper;

    @InjectMocks
    private AtmServiceImpl service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void findById_shouldReturnAtm() {
        Long id = 1L;
        AtmEntity entity = new AtmEntity();
        AtmDto dto = new AtmDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        AtmDto result = service.findById(id);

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
    @DisplayName("Сохранение Atm, успешно")
    void create_shouldCreateAtm() {
        AtmDto inputDto = new AtmDto();
        AtmEntity entity = new AtmEntity();
        AtmDto outputDto = new AtmDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        AtmDto result = service.create(inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("Сохранение Atm, некорректный DTO, ошибка")
    void create_shouldThrowIllegalArgumentException_whenInputDtoIsInvalid() {
        AtmDto inputDto = new AtmDto();

        when(mapper.toEntity(inputDto)).thenThrow(new IllegalArgumentException());

        assertThrows(IllegalArgumentException.class, () -> service.create(inputDto));
    }

    @Test
    @DisplayName("Обновление Atm, успешно")
    void update_shouldUpdateAtm() {
        Long id = 1L;
        AtmDto inputDto = new AtmDto();
        AtmEntity existingEntity = new AtmEntity();
        AtmEntity updatedEntity = new AtmEntity();
        AtmDto outputDto = new AtmDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        AtmDto result = service.update(id, inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(updatedEntity);
    }

    @Test
    @DisplayName("Обновление Atm, по несуществующему id, ошибка")
    void update_shouldThrowEntityNotFoundException() {
        Long id = 1L;
        AtmDto inputDto = new AtmDto();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.update(id, inputDto));
    }

    @Test
    @DisplayName("Поиск всех Atm по списку id, успешно")
    void findAllById_shouldReturnAtms() {
        List<Long> ids = List.of(1L, 2L);
        List<AtmEntity> entities = List.of(new AtmEntity());
        List<AtmDto> dtos = List.of(new AtmDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<AtmDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }

    @Test
    @DisplayName("Поиск всех Atm по пустому списку id, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenIdsListIsEmpty() {
        List<Long> ids = List.of();

        when(repository.findAllById(ids)).thenReturn(List.of());

        List<AtmDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Поиск всех Atm по списку id, некоторые не найдены, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenEntitiesNotFound() {
        List<Long> ids = List.of(1L, 2L);

        when(repository.findAllById(ids)).thenReturn(List.of());

        List<AtmDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

}