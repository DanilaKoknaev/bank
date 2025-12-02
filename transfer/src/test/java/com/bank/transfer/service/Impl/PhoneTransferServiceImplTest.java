package com.bank.transfer.service.Impl;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entity.PhoneTransferEntity;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.repository.PhoneTransferRepository;
import com.bank.transfer.service.common.EntityNotFoundReturner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PhoneTransferServiceImplTest {

    @Mock
    private PhoneTransferRepository repository;

    @Mock
    private PhoneTransferMapper mapper;

    @Mock
    private EntityNotFoundReturner notFoundReturner;

    @InjectMocks
    private PhoneTransferServiceImpl service;

    @Test
    @DisplayName("Поиск всех переводов по телефону по списку id, успешно")
    void findAllById_ShouldReturnListOfTransfers() {
        List<Long> ids = Arrays.asList(1L, 2L);
        PhoneTransferEntity entity1 = new PhoneTransferEntity(
                1L,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        PhoneTransferEntity entity2 = new PhoneTransferEntity(
                2L,
                79098765432L,
                BigDecimal.valueOf(2000),
                "Transfer",
                2L
        );

        PhoneTransferDto dto1 = new PhoneTransferDto(
                1L,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        PhoneTransferDto dto2 = new PhoneTransferDto(
                2L,
                79098765432L,
                BigDecimal.valueOf(2000),
                "Transfer",
                2L
        );

        when(repository.findById(1L)).thenReturn(Optional.of(entity1));
        when(repository.findById(2L)).thenReturn(Optional.of(entity2));
        when(mapper.toDto(entity1)).thenReturn(dto1);
        when(mapper.toDto(entity2)).thenReturn(dto2);

        List<PhoneTransferDto> result = service.findAllById(ids);

        assertEquals(2, result.size());
        assertTrue(result.contains(dto1));
        assertTrue(result.contains(dto2));

        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).findById(2L);
        verify(mapper, times(1)).toDto(entity1);
        verify(mapper, times(1)).toDto(entity2);
    }

    @Test
    @DisplayName("Поиск всех переводов по телефону по списку id с несуществующим id, ошибка")
    void findAllById_WithNonExistentId_ShouldThrowException() {
        List<Long> ids = Arrays.asList(1L, 999L);
        PhoneTransferEntity entity1 = new PhoneTransferEntity(
                1L,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        PhoneTransferDto dto1 = new PhoneTransferDto(
                1L,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );

        EntityNotFoundException exception = new EntityNotFoundException(
                "Не найден перевод по номеру телефона с ID 999"
        );

        when(repository.findById(1L)).thenReturn(Optional.of(entity1));
        when(repository.findById(999L)).thenReturn(Optional.empty());
        when(mapper.toDto(entity1)).thenReturn(dto1);
        when(notFoundReturner.getEntityNotFoundException(
                eq(999L),
                eq("Не найден перевод по номеру телефона с ID ")
        )).thenReturn(exception);

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            service.findAllById(ids);
        });

        assertEquals(exception.getMessage(), thrown.getMessage());
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Поиск перевода по телефону по id, успешно")
    void findById_WhenTransferExists_ShouldReturnTransfer() {
        Long id = 1L;
        PhoneTransferEntity entity = new PhoneTransferEntity(
                id,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        PhoneTransferDto expected = new PhoneTransferDto(
                id,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(expected);

        PhoneTransferDto result = service.findById(id);

        assertEquals(expected, result);
        verify(repository, times(1)).findById(id);
    }

    @Test
    @DisplayName("Поиск перевода по телефону по несуществующему id, ошибка")
    void findById_WhenTransferNotExists_ShouldThrowException() {
        Long id = 999L;
        EntityNotFoundException exception = new EntityNotFoundException(
                "Не найден перевод по номеру телефона с ID " + id
        );

        when(repository.findById(id)).thenReturn(Optional.empty());
        when(notFoundReturner.getEntityNotFoundException(
                eq(id),
                eq("Не найден перевод по номеру телефона с ID ")
        )).thenReturn(exception);

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            service.findById(id);
        });

        assertEquals(exception.getMessage(), thrown.getMessage());
        verify(repository, times(1)).findById(id);
    }

    @Test
    @DisplayName("Сохранение перевода по телефону, успешно")
    void save_ShouldSaveAndReturnTransfer() {
        PhoneTransferDto input = new PhoneTransferDto(
                null,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        PhoneTransferEntity entity = new PhoneTransferEntity(
                null,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        PhoneTransferEntity savedEntity = new PhoneTransferEntity(
                1L,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        PhoneTransferDto expected = new PhoneTransferDto(
                1L,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );

        when(mapper.toEntity(input)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(savedEntity);
        when(mapper.toDto(savedEntity)).thenReturn(expected);

        PhoneTransferDto result = service.save(input);

        assertEquals(expected, result);
        verify(repository, times(1)).save(entity);
    }

    @Test
    @DisplayName("Обновление существующего перевода по телефону, успешно")
    void update_WhenTransferExists_ShouldUpdateAndReturnTransfer() {
        Long id = 1L;
        PhoneTransferDto input = new PhoneTransferDto(
                null,
                79123456789L,
                BigDecimal.valueOf(1500),
                "Updated Payment",
                1L
        );
        PhoneTransferEntity existingEntity = new PhoneTransferEntity(
                id,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        PhoneTransferEntity updatedEntity = new PhoneTransferEntity(
                id,
                79123456789L,
                BigDecimal.valueOf(1500),
                "Updated Payment",
                1L
        );
        PhoneTransferDto expected = new PhoneTransferDto(
                id,
                79123456789L,
                BigDecimal.valueOf(1500),
                "Updated Payment",
                1L
        );

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(input, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(expected);

        PhoneTransferDto result = service.update(id, input);

        assertEquals(expected, result);
        verify(repository, times(1)).findById(id);
        verify(repository, times(1)).save(updatedEntity);
    }

    @Test
    @DisplayName("Обновление несуществующего перевода по телефону, ошибка")
    void update_WhenTransferNotExists_ShouldThrowException() {
        Long id = 999L;
        PhoneTransferDto input = new PhoneTransferDto(
                null,
                79123456789L,
                BigDecimal.valueOf(1500),
                "Updated Payment",
                1L
        );
        EntityNotFoundException exception = new EntityNotFoundException(
                "Не найден перевод по номеру телефона с ID " + id
        );

        when(repository.findById(id)).thenReturn(Optional.empty());
        when(notFoundReturner.getEntityNotFoundException(
                eq(id),
                eq("Не найден перевод по номеру телефона с ID ")
        )).thenReturn(exception);

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            service.update(id, input);
        });

        assertEquals(exception.getMessage(), thrown.getMessage());
        verify(repository, times(1)).findById(id);
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Поиск всех переводов по телефону по пустому списку id, успешно")
    void findAllById_WithEmptyList_ShouldReturnEmptyList() {
        List<Long> ids = Arrays.asList();

        List<PhoneTransferDto> result = service.findAllById(ids);

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(repository, never()).findById(any());
    }

    @Test
    @DisplayName("Поиск перевода по телефону с отрицательным id, ошибка")
    void findById_WithNegativeId_ShouldThrowException() {
        Long id = -1L;
        EntityNotFoundException exception = new EntityNotFoundException(
                "Не найден перевод по номеру телефона с ID " + id
        );

        when(repository.findById(id)).thenReturn(Optional.empty());
        when(notFoundReturner.getEntityNotFoundException(
                eq(id),
                eq("Не найден перевод по номеру телефона с ID ")
        )).thenReturn(exception);

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            service.findById(id);
        });

        assertEquals(exception.getMessage(), thrown.getMessage());
        verify(repository, times(1)).findById(id);
    }
}