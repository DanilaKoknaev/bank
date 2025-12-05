package com.bank.profile.controller;

import com.bank.profile.dto.AuditDto;
import com.bank.profile.service.AuditService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import javax.persistence.EntityNotFoundException;

import static org.mockito.Mockito.when;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@WebMvcTest(AuditController.class)
class AuditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuditService service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void read_shouldReturnAuditResponse() throws Exception {
        Long id = 1L;
        AuditDto dto = new AuditDto();

        when(service.findById(id)).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.get("/audit/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск по несуществующему id, ошибка")
    void read_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 99L;

        when(service.findById(id)).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.get("/audit/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }
}
