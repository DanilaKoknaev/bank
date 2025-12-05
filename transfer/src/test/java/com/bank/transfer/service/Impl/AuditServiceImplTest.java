package com.bank.transfer.service.Impl;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.entity.AuditEntity;
import com.bank.transfer.mapper.AuditMapper;
import com.bank.transfer.repository.AuditRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.persistence.EntityNotFoundException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuditServiceImplTest {

    @Mock
    private AuditRepository repository;

    @Mock
    private AuditMapper mapper;

    @InjectMocks
    private AuditServiceImpl service;

    @Test
    @DisplayName("Поиск аудита по id, успешно")
    void findById_WhenAuditExists_ShouldReturnAudit() {
        Long id = 1L;
        AuditEntity entity = new AuditEntity(
                id,
                "AccountTransfer",
                "CREATE",
                "user1",
                "user1",
                Timestamp.valueOf(LocalDateTime.now()),
                Timestamp.valueOf(LocalDateTime.now()),
                "{}",
                "{}"
        );
        AuditDto expected = new AuditDto(
                id,
                "AccountTransfer",
                "CREATE",
                "user1",
                "user1",
                entity.getCreatedAt(),
                entity.getModifiedAt(),
                "{}",
                "{}"
        );

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(expected);

        AuditDto result = service.findById(id);

        assertEquals(expected, result);
        assertNotNull(result);
        assertEquals(id, result.getId());
        assertEquals("AccountTransfer", result.getEntityType());
        assertEquals("CREATE", result.getOperationType());
        assertEquals("user1", result.getCreatedBy());
        assertEquals("user1", result.getModifiedBy());

        verify(repository, times(1)).findById(id);
        verify(mapper, times(1)).toDto(entity);
    }

    @Test
    @DisplayName("Поиск аудита по несуществующему id, ошибка")
    void findById_WhenAuditNotExists_ShouldThrowException() {
        Long id = 999L;
        when(repository.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            service.findById(id);
        });

        assertTrue(thrown.getMessage().contains("Не найден аудит с ID"));
        verify(repository, times(1)).findById(id);
    }

    @Test
    @DisplayName("Поиск аудита с отрицательным id, ошибка")
    void findById_WithNegativeId_ShouldThrowException() {
        Long id = -1L;
        when(repository.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            service.findById(id);
        });

        assertTrue(thrown.getMessage().contains("Не найден аудит с ID"));
        verify(repository, times(1)).findById(id);
    }

    @Test
    @DisplayName("Поиск аудита с полными данными, успешно")
    void findById_WithCompleteData_ShouldReturnAudit() {
        Long id = 2L;
        Timestamp createdAt = Timestamp.valueOf(LocalDateTime.of(2024, 1, 1, 10, 30, 0));
        Timestamp modifiedAt = Timestamp.valueOf(LocalDateTime.of(2024, 1, 1, 11, 0, 0));

        AuditEntity entity = new AuditEntity(
                id,
                "CardTransfer",
                "UPDATE",
                "admin",
                "moderator",
                createdAt,
                modifiedAt,
                "{\"amount\":2000,\"cardNumber\":\"1234567890123456\"}",
                "{\"amount\":1500,\"cardNumber\":\"1234567890123456\"}"
        );
        AuditDto expected = new AuditDto(
                id,
                "CardTransfer",
                "UPDATE",
                "admin",
                "moderator",
                createdAt,
                modifiedAt,
                "{\"amount\":2000,\"cardNumber\":\"1234567890123456\"}",
                "{\"amount\":1500,\"cardNumber\":\"1234567890123456\"}"
        );

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(expected);

        AuditDto result = service.findById(id);

        assertEquals(expected, result);
        assertEquals(createdAt, result.getCreatedAt());
        assertEquals(modifiedAt, result.getModifiedAt());
        assertTrue(result.getNewEntityJson().contains("2000"));
        assertTrue(result.getEntityJson().contains("1500"));

        verify(repository, times(1)).findById(id);
        verify(mapper, times(1)).toDto(entity);
    }
}