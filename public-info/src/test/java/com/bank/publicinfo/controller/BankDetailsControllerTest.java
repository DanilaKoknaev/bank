package com.bank.publicinfo.controller;

import com.bank.publicinfo.dto.BankDetailsDto;
import com.bank.publicinfo.service.BankDetailsService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import javax.persistence.EntityNotFoundException;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@WebMvcTest(BankDetailsController.class)
class BankDetailsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BankDetailsService service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void read_shouldReturnBankDetails() throws Exception {
        Long id = 1L;
        BankDetailsDto dto = new BankDetailsDto();

        when(service.findById(id)).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.get("/bank/details/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск по несуществующему id, ошибка")
    void read_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 67L;

        when(service.findById(id)).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.get("/bank/details/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("Создание BankDetails, успешно")
    void create_shouldReturnBankDetails() throws Exception {
        BankDetailsDto dto = new BankDetailsDto();

        when(service.create(any(BankDetailsDto.class))).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.post("/bank/details/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Создание BankDetails с некорректными данными, ошибка")
    void create_shouldReturnBadRequestForInvalidInput() throws Exception {
        when(service.create(any(BankDetailsDto.class))).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.post("/bank/details/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"invalidField\": \"invalidValue\"}"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    @DisplayName("Обновление BankDetails по id, успешно")
    void update_shouldReturnBankDetails() throws Exception {
        Long id = 1L;
        BankDetailsDto dto = new BankDetailsDto();

        when(service.update(eq(id), any(BankDetailsDto.class))).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.put("/bank/details/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Обновление BankDetails по несуществующему id, ошибка")
    void update_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 67L;

        when(service.update(eq(id), any(BankDetailsDto.class))).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.put("/bank/details/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("Обновление BankDetails с некорректными данными, ошибка")
    void update_shouldReturnBadRequestForInvalidInput() throws Exception {
        Long id = 1L;

        when(service.update(eq(id), any(BankDetailsDto.class))).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.put("/bank/details/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"invalidField\": \"invalidValue\"}"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    @DisplayName("Поиск всех BankDetails по списку id, успешно")
    void readAll_shouldReturnBankDetails() throws Exception {
        List<BankDetailsDto> dtos = List.of(new BankDetailsDto());

        when(service.findAllById(anyList())).thenReturn(dtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/bank/details/read/all")
                        .param("ids", "1", "2"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск всех BankDetails с некорректными id, ошибка")
    void readAll_shouldReturnBadRequestForInvalidIds() throws Exception {

        when(service.findAllById(anyList())).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.get("/bank/details/read/all")
                        .param("ids", "invalid", "2"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

}