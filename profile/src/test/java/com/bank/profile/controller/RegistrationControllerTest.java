package com.bank.profile.controller;

import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.service.RegistrationService;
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

@WebMvcTest(RegistrationController.class)
class RegistrationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RegistrationService service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void read_shouldReturnRegistration() throws Exception {
        Long id = 1L;
        RegistrationDto dto = new RegistrationDto();

        when(service.findById(id)).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.get("/registration/read/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск по несуществующему id, ошибка")
    void read_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 99L;

        when(service.findById(id)).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.get("/registration/read/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("Создание Registration, успешно")
    void create_shouldReturnRegistration() throws Exception {
        RegistrationDto dto = new RegistrationDto();

        when(service.save(any(RegistrationDto.class))).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.post("/registration/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Создание Registration с некорректными данными, ошибка")
    void create_shouldReturnBadRequestForInvalidInput() throws Exception {
        when(service.save(any(RegistrationDto.class))).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.post("/registration/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"invalidField\": \"invalidValue\"}"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    @DisplayName("Обновление Registration по id, успешно")
    void update_shouldReturnRegistration() throws Exception {
        Long id = 1L;
        RegistrationDto dto = new RegistrationDto();

        when(service.update(eq(id), any(RegistrationDto.class))).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.put("/registration/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Обновление Registration по несуществующему id, ошибка")
    void update_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 99L;

        when(service.update(eq(id), any(RegistrationDto.class))).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.put("/registration/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("Обновление Registration с некорректными данными, ошибка")
    void update_shouldReturnBadRequestForInvalidInput() throws Exception {
        Long id = 1L;

        when(service.update(eq(id), any(RegistrationDto.class))).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.put("/registration/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"invalidField\": \"invalidValue\"}"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    @DisplayName("Поиск всех Registrations по списку id, успешно")
    void readAll_shouldReturnAllRegistrations() throws Exception {
        List<RegistrationDto> dtos = List.of(new RegistrationDto());

        when(service.findAllById(anyList())).thenReturn(dtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/registration/read/all")
                        .param("ids", "1", "2"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск всех Registrations с некорректными id, ошибка")
    void readAll_shouldReturnBadRequestForInvalidIds() throws Exception {
        when(service.findAllById(anyList())).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.get("/registration/read/all")
                        .param("ids", "invalid", "2"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }
}
