package com.bank.profile.controller;

import com.bank.profile.dto.PassportDto;
import com.bank.profile.service.PassportService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import javax.persistence.EntityNotFoundException;

@WebMvcTest(PassportController.class)
class PassportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PassportService service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void read_shouldReturnPassport() throws Exception {
        Long id = 1L;
        PassportDto dto = new PassportDto();

        when(service.findById(id)).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.get("/passport/read/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск по несуществующему id, ошибка")
    void read_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 99L;

        when(service.findById(id)).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.get("/passport/read/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("Создание Passport, успешно")
    void create_shouldReturnPassport() throws Exception {
        PassportDto dto = new PassportDto();

        when(service.save(dto)).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.post("/passport/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Создание Passport с некорректными данными, ошибка")
    void create_shouldReturnBadRequestForInvalidInput() throws Exception {
        when(service.save(any(PassportDto.class))).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.post("/passport/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"invalidField\": \"invalidValue\"}"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    @DisplayName("Обновление Passport по id, успешно")
    void update_shouldReturnPassport() throws Exception {
        Long id = 1L;
        PassportDto dto = new PassportDto();

        when(service.update(id, dto)).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.put("/passport/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Обновление Passport по несуществующему id, ошибка")
    void update_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 99L;
        PassportDto dto = new PassportDto();

        when(service.update(eq(id), any(PassportDto.class))).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.put("/passport/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("Обновление Passport с некорректными данными, ошибка")
    void update_shouldReturnBadRequestForInvalidInput() throws Exception {
        Long id = 1L;

        when(service.update(eq(id), any(PassportDto.class))).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.put("/passport/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"invalidField\": \"invalidValue\"}"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    @DisplayName("Поиск всех Passports по списку id, успешно")
    void readAll_shouldReturnPassports() throws Exception {
        List<PassportDto> dtos = List.of(new PassportDto());

        when(service.findAllById(List.of(1L, 2L))).thenReturn(dtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/passport/read/all")
                        .param("ids", "1", "2"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск всех Passports с некорректными id, ошибка")
    void readAll_shouldReturnBadRequestForInvalidIds() throws Exception {
        when(service.findAllById(anyList())).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.get("/passport/read/all")
                        .param("ids", "invalid", "2"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }
}
