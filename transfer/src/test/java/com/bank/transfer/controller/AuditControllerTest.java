package com.bank.transfer.controller;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.service.AuditService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.sql.Timestamp;
import java.time.LocalDateTime;
// TODO разверни импорты
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuditController.class)
class AuditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuditService service;
// TODO на каждый метод пишется по 2 теста - с позитивным и негативным сценарием

    // TODO добавь @DisplayName() с понятным описанием теста на русском по типу:
    //  "Поиск по id, успешно", "Поиск по несуществующему id, ошибка"
    @Test
    void read_ShouldReturnAudit() throws Exception {
        Long id = 1L;
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        AuditDto expected = new AuditDto(id, "AccountTransfer", "CREATE", "user1", "user1",
                Timestamp.valueOf(LocalDateTime.now()), Timestamp.valueOf(LocalDateTime.now()),
                "{\"amount\":1000}", "{\"amount\":500}");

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
}