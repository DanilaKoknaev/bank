package com.bank.transfer.service.Impl;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.entity.AccountTransferEntity;
import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.repository.AccountTransferRepository;
import com.bank.transfer.service.common.EntityNotFoundReturner;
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
// TODO разверни импорты
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountTransferServiceImplTest {

    @Mock
    private AccountTransferRepository repository;

    @Mock
    private AccountTransferMapper mapper;

    @Mock
    private EntityNotFoundReturner notFoundReturner;

    @InjectMocks
    private AccountTransferServiceImpl service;

    // TODO на каждый метод пишется по 2 теста - с позитивным и негативным сценарием

    // TODO добавь @DisplayName() с понятным описанием теста на русском по типу:
    //  "Поиск по id, успешно", "Поиск по несуществующему id, ошибка"
    @Test
    void findAllById_ShouldReturnListOfTransfers() {
        List<Long> ids = Arrays.asList(1L, 2L);
// TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        AccountTransferEntity entity1 = new AccountTransferEntity(1L, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferEntity entity2 = new AccountTransferEntity(2L, 789012L, BigDecimal.valueOf(2000), "Transfer", 2L);

        AccountTransferDto dto1 = new AccountTransferDto(1L, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferDto dto2 = new AccountTransferDto(2L, 789012L, BigDecimal.valueOf(2000), "Transfer", 2L);

        when(repository.findById(1L)).thenReturn(Optional.of(entity1));
        when(repository.findById(2L)).thenReturn(Optional.of(entity2));
        when(mapper.toDto(entity1)).thenReturn(dto1);
        when(mapper.toDto(entity2)).thenReturn(dto2);

        List<AccountTransferDto> result = service.findAllById(ids);

        assertEquals(2, result.size());
        assertTrue(result.contains(dto1));
        assertTrue(result.contains(dto2));

        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).findById(2L);
        verify(mapper, times(1)).toDto(entity1);
        verify(mapper, times(1)).toDto(entity2);
    }

    @Test
    void findAllById_WithNonExistentId_ShouldThrowException() {
        List<Long> ids = Arrays.asList(1L, 999L);
// TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        AccountTransferEntity entity1 = new AccountTransferEntity(1L, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferDto dto1 = new AccountTransferDto(1L, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);

        EntityNotFoundException exception = new EntityNotFoundException("Не найден перевод по номеру счета с ID 999");

        when(repository.findById(1L)).thenReturn(Optional.of(entity1));
        when(repository.findById(999L)).thenReturn(Optional.empty());
        when(mapper.toDto(entity1)).thenReturn(dto1);
        when(notFoundReturner.getEntityNotFoundException(999L, "Не найден перевод по номеру счета с ID "))
                .thenReturn(exception);

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            service.findAllById(ids);
        });

        assertEquals(exception.getMessage(), thrown.getMessage());
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).findById(999L);
    }

    @Test
    void findAllById_WithEmptyList_ShouldReturnEmptyList() {
        List<Long> ids = Arrays.asList();

        List<AccountTransferDto> result = service.findAllById(ids);

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(repository, never()).findById(any());
    }


    @Test
    void findById_WhenTransferExists_ShouldReturnTransfer() {
        Long id = 1L;
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        AccountTransferEntity entity = new AccountTransferEntity(id, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferDto expected = new AccountTransferDto(id, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(expected);

        AccountTransferDto result = service.findById(id);

        assertEquals(expected, result);
        verify(repository, times(1)).findById(id);
    }

    @Test
    void findById_WhenTransferNotExists_ShouldThrowException() {
        Long id = 999L;
        EntityNotFoundException exception = new EntityNotFoundException("Не найден перевод по номеру счета с ID " + id);

        when(repository.findById(id)).thenReturn(Optional.empty());
        when(notFoundReturner.getEntityNotFoundException(id, "Не найден перевод по номеру счета с ID ")).thenReturn(exception);

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            service.findById(id);
        });

        assertEquals(exception.getMessage(), thrown.getMessage());
        verify(repository, times(1)).findById(id);
    }

    @Test
    void save_ShouldSaveAndReturnTransfer() {
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        AccountTransferDto input = new AccountTransferDto(null, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferEntity entity = new AccountTransferEntity(null, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferEntity savedEntity = new AccountTransferEntity(1L, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferDto expected = new AccountTransferDto(1L, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);

        when(mapper.toEntity(input)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(savedEntity);
        when(mapper.toDto(savedEntity)).thenReturn(expected);

        AccountTransferDto result = service.save(input);

        assertEquals(expected, result);
        verify(repository, times(1)).save(entity);
    }

    @Test
    void update_WhenTransferExists_ShouldUpdateAndReturnTransfer() {
        Long id = 1L;
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        AccountTransferDto input = new AccountTransferDto(null, 123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        AccountTransferEntity existingEntity = new AccountTransferEntity(id, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferEntity updatedEntity = new AccountTransferEntity(id, 123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        AccountTransferDto expected = new AccountTransferDto(id, 123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(input, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(expected);

        AccountTransferDto result = service.update(id, input);

        assertEquals(expected, result);
        verify(repository, times(1)).findById(id);
        verify(repository, times(1)).save(updatedEntity);
    }

    @Test
    void update_WhenTransferNotExists_ShouldThrowException() {
        Long id = 999L;
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        AccountTransferDto input = new AccountTransferDto(null, 123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        EntityNotFoundException exception = new EntityNotFoundException("Не найден перевод по номеру счета с ID " + id);

        when(repository.findById(id)).thenReturn(Optional.empty());
        when(notFoundReturner.getEntityNotFoundException(id, "Не найден перевод по номеру счета с ID ")).thenReturn(exception);

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            service.update(id, input);
        });

        assertEquals(exception.getMessage(), thrown.getMessage());
        verify(repository, times(1)).findById(id);
        verify(repository, never()).save(any());
    }
}