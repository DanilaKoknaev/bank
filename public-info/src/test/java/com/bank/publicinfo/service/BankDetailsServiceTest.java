package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.BankDetailsDto;
import com.bank.publicinfo.entity.BankDetailsEntity;
import com.bank.publicinfo.mapper.BankDetailsMapper;
import com.bank.publicinfo.repository.BankDetailsRepository;
import com.bank.publicinfo.service.impl.BankDetailsServiceImpl;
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
class BankDetailsServiceTest {

    @Mock
    private BankDetailsRepository repository;

    @Mock
    private BankDetailsMapper mapper;

    @InjectMocks
    private BankDetailsServiceImpl service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void findById_shouldReturnBankDetails() {
        Long id = 1L;
        BankDetailsEntity entity = new BankDetailsEntity();
        BankDetailsDto dto = new BankDetailsDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        BankDetailsDto result = service.findById(id);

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
    @DisplayName("Сохранение BankDetails, успешно")
    void create_shouldCreateBankDetails() {
        BankDetailsDto inputDto = new BankDetailsDto();
        BankDetailsEntity entity = new BankDetailsEntity();
        BankDetailsDto outputDto = new BankDetailsDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        BankDetailsDto result = service.create(inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("Сохранение BankDetails, некорректный DTO, ошибка")
    void create_shouldThrowIllegalArgumentException_whenInputDtoIsInvalid() {
        BankDetailsDto inputDto = new BankDetailsDto();

        when(mapper.toEntity(inputDto)).thenThrow(new IllegalArgumentException());

        assertThrows(IllegalArgumentException.class, () -> service.create(inputDto));
    }

    @Test
    @DisplayName("Обновление BankDetails, успешно")
    void update_shouldUpdateBankDetails() {
        Long id = 1L;
        BankDetailsDto inputDto = new BankDetailsDto();
        BankDetailsEntity existingEntity = new BankDetailsEntity();
        BankDetailsEntity updatedEntity = new BankDetailsEntity();
        BankDetailsDto outputDto = new BankDetailsDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        BankDetailsDto result = service.update(id, inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(updatedEntity);
    }

    @Test
    @DisplayName("Обновление BankDetails, по несуществующему id, ошибка")
    void update_shouldThrowEntityNotFoundException() {
        Long id = 1L;
        BankDetailsDto inputDto = new BankDetailsDto();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.update(id, inputDto));
    }

    @Test
    @DisplayName("Поиск всех BankDetails по списку id, успешно")
    void findAllById_shouldReturnBankDetails() {
        List<Long> ids = List.of(1L, 2L);
        List<BankDetailsEntity> entities = List.of(new BankDetailsEntity());
        List<BankDetailsDto> dtos = List.of(new BankDetailsDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<BankDetailsDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }

    @Test
    @DisplayName("Поиск всех BankDetails по пустому списку id, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenIdsListIsEmpty() {
        List<Long> ids = List.of();

        when(repository.findAllById(ids)).thenReturn(List.of());

        List<BankDetailsDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Поиск всех BankDetails по списку id, некоторые не найдены, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenEntitiesNotFound() {
        List<Long> ids = List.of(1L, 2L);

        when(repository.findAllById(ids)).thenReturn(List.of());

        List<BankDetailsDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

}

