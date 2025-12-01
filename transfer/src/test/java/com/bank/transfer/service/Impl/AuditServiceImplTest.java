package com.bank.transfer.service.Impl;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.entity.AuditEntity;
import com.bank.transfer.mapper.AuditMapper;
import com.bank.transfer.repository.AuditRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.persistence.EntityNotFoundException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Optional;
// TODO разверни импорты
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuditServiceImplTest {

    @Mock
    private AuditRepository repository;

    @Mock
    private AuditMapper mapper;

    @InjectMocks
    private AuditServiceImpl service;
    // TODO добавь @DisplayName() с понятным описанием теста на русском по типу:
    //  "Поиск по id, успешно", "Поиск по несуществующему id, ошибка"
    @Test
    void findById_WhenAuditExists_ShouldReturnAudit() {
        Long id = 1L;
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        AuditEntity entity = new AuditEntity(id, "AccountTransfer", "CREATE", "user1", "user1",
                Timestamp.valueOf(LocalDateTime.now()), Timestamp.valueOf(LocalDateTime.now()),
                "{}", "{}");
        AuditDto expected = new AuditDto(id, "AccountTransfer", "CREATE", "user1", "user1",
                entity.getCreatedAt(), entity.getModifiedAt(), "{}", "{}");

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(expected);

        AuditDto result = service.findById(id);

        assertEquals(expected, result);
        verify(repository, times(1)).findById(id);
    }

    @Test
    void findById_WhenAuditNotExists_ShouldThrowException() {
        Long id = 999L;
        when(repository.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            service.findById(id);
        });

        assertTrue(thrown.getMessage().contains("Не найден аудит с ID"));
        verify(repository, times(1)).findById(id);
    }
}