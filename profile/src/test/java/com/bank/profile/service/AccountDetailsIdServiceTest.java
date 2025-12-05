package com.bank.profile.service;

import com.bank.profile.dto.AccountDetailsIdDto;
import com.bank.profile.entity.AccountDetailsIdEntity;
import com.bank.profile.mapper.AccountDetailsIdMapper;
import com.bank.profile.repository.AccountDetailsIdRepository;
import com.bank.profile.service.impl.AccountDetailsIdServiceImp;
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
class AccountDetailsIdServiceTest {

    @Mock
    private AccountDetailsIdRepository repository;

    @Mock
    private AccountDetailsIdMapper mapper;

    @InjectMocks
    private AccountDetailsIdServiceImp service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void findById_shouldReturnAccountDetailsId() {
        Long id = 1L;
        AccountDetailsIdEntity entity = new AccountDetailsIdEntity();
        AccountDetailsIdDto dto = new AccountDetailsIdDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        AccountDetailsIdDto result = service.findById(id);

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
    @DisplayName("Сохранение AccountDetailsId, успешно")
    void save_shouldSaveAccountDetailsId() {
        AccountDetailsIdDto inputDto = new AccountDetailsIdDto();
        AccountDetailsIdEntity entity = new AccountDetailsIdEntity();
        AccountDetailsIdDto outputDto = new AccountDetailsIdDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        AccountDetailsIdDto result = service.save(inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    @DisplayName("Сохранение AccountDetailsId, некорректный DTO, ошибка")
    void save_shouldThrowIllegalArgumentException_whenInputDtoIsInvalid() {
        AccountDetailsIdDto inputDto = new AccountDetailsIdDto();
        when(mapper.toEntity(inputDto)).thenThrow(new IllegalArgumentException());

        assertThrows(IllegalArgumentException.class, () -> service.save(inputDto));
    }

    @Test
    @DisplayName("Обновление AccountDetailsId, успешно")
    void update_shouldUpdateAccountDetailsId() {
        Long id = 1L;
        AccountDetailsIdDto inputDto = new AccountDetailsIdDto();
        AccountDetailsIdEntity existingEntity = new AccountDetailsIdEntity();
        AccountDetailsIdEntity updatedEntity = new AccountDetailsIdEntity();
        AccountDetailsIdDto outputDto = new AccountDetailsIdDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        AccountDetailsIdDto result = service.update(id, inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    @DisplayName("Обновление AccountDetailsId, по несуществующему id, ошибка")
    void update_shouldThrowEntityNotFoundException() {
        Long id = 1L;
        AccountDetailsIdDto inputDto = new AccountDetailsIdDto();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.update(id, inputDto));
    }

    @Test
    @DisplayName("Поиск всех AccountDetailsId по списку id, успешно")
    void findAllById_shouldReturnAccountDetailsIds() {
        List<Long> ids = List.of(1L, 2L);
        List<AccountDetailsIdEntity> entities = List.of(new AccountDetailsIdEntity());
        List<AccountDetailsIdDto> dtos = List.of(new AccountDetailsIdDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<AccountDetailsIdDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }

    @Test
    @DisplayName("Поиск всех AccountDetailsId по пустому списку id, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenIdsListIsEmpty() {
        List<Long> ids = List.of();
        when(repository.findAllById(ids)).thenReturn(List.of());

        List<AccountDetailsIdDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Поиск всех AccountDetailsId по списку id, некоторые не найдены, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenEntitiesNotFound() {
        List<Long> ids = List.of(1L, 2L);
        when(repository.findAllById(ids)).thenReturn(List.of());

        List<AccountDetailsIdDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }
}
