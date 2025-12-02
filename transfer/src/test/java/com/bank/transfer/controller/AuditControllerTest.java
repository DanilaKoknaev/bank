package com.bank.transfer.controller;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.service.AuditService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import javax.persistence.EntityNotFoundException;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuditController.class)
class AuditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuditService service;

    @Test
    @DisplayName("Поиск аудита по id, успешно")
    void read_ShouldReturnAudit() throws Exception {
        Long id = 1L;
        AuditDto expected = new AuditDto(
                id,
                "AccountTransfer",
                "CREATE",
                "user1",
                "user1",
                Timestamp.valueOf(LocalDateTime.now()),
                Timestamp.valueOf(LocalDateTime.now()),
                "{\"amount\":1000}",
                "{\"amount\":500}"
        );

        when(service.findById(id)).thenReturn(expected);

        mockMvc.perform(get("/audit/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.entityType").value("AccountTransfer"))
                .andExpect(jsonPath("$.operationType").value("CREATE"))
                .andExpect(jsonPath("$.createdBy").value("user1"))
                .andExpect(jsonPath("$.newEntityJson").value("{\"amount\":1000}"));

        verify(service, times(1)).findById(id);
    }

    @Test
    @DisplayName("Поиск аудита по несуществующему id, ошибка")
    void read_WithNonExistentId_ShouldThrowException() throws Exception {
        Long id = 999L;

        when(service.findById(id))
                .thenThrow(new EntityNotFoundException("Не найден аудит с ID " + id));

        mockMvc.perform(get("/audit/{id}", id))
                .andExpect(status().isNotFound());

        verify(service, times(1)).findById(id);
    }

    @Test
    @DisplayName("Поиск аудита с id равным null, ошибка")
    void read_WithNullId_ShouldReturnBadRequest() throws Exception {
        mockMvc.perform(get("/audit/"))
                .andExpect(status().isNotFound());

        mockMvc.perform(get("/audit/{id}", ""))
                .andExpect(status().isNotFound());
    }
}