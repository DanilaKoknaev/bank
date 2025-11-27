package com.bank.transfer.controller;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.service.AuditService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Timestamp;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuditControllerTest {

    @Mock
    private AuditService service;

    @InjectMocks
    private AuditController controller;

    @Test
    void read_ShouldReturnAudit() {
        Long id = 1L;
        AuditDto expected = new AuditDto(id, "AccountTransfer", "CREATE", "user1", "user1",
                Timestamp.valueOf(LocalDateTime.now()), Timestamp.valueOf(LocalDateTime.now()),
                "{}", "{}");
        when(service.findById(id)).thenReturn(expected);

        AuditDto result = controller.read(id);

        assertEquals(expected, result);
        verify(service, times(1)).findById(id);
    }
}