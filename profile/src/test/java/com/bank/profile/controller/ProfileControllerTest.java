package com.bank.profile.controller;

import com.bank.profile.dto.ProfileDto;
import com.bank.profile.service.ProfileService;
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

@WebMvcTest(ProfileController.class)
class ProfileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProfileService service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void read_shouldReturnProfile() throws Exception {
        Long id = 1L;
        ProfileDto dto = new ProfileDto();

        when(service.findById(id)).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.get("/profile/read/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск по несуществующему id, ошибка")
    void read_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 99L;

        when(service.findById(id)).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.get("/profile/read/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("Создание Profile, успешно")
    void create_shouldReturnProfile() throws Exception {
        ProfileDto dto = new ProfileDto();

        when(service.save(any(ProfileDto.class))).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.post("/profile/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Создание Profile с некорректными данными, ошибка")
    void create_shouldReturnBadRequestForInvalidInput() throws Exception {
        when(service.save(any(ProfileDto.class))).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.post("/profile/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"invalidField\": \"invalidValue\"}"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    @DisplayName("Обновление Profile по id, успешно")
    void update_shouldReturnProfile() throws Exception {
        Long id = 1L;
        ProfileDto dto = new ProfileDto();

        when(service.update(eq(id), any(ProfileDto.class))).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.put("/profile/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Обновление Profile по несуществующему id, ошибка")
    void update_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 99L;

        when(service.update(eq(id), any(ProfileDto.class))).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.put("/profile/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("Обновление Profile с некорректными данными, ошибка")
    void update_shouldReturnBadRequestForInvalidInput() throws Exception {
        Long id = 1L;

        when(service.update(eq(id), any(ProfileDto.class))).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.put("/profile/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"invalidField\": \"invalidValue\"}"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    @DisplayName("Поиск всех Profiles по списку id, успешно")
    void readAll_shouldReturnProfiles() throws Exception {
        List<ProfileDto> dtos = List.of(new ProfileDto());

        when(service.findAllById(anyList())).thenReturn(dtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/profile/read/all")
                        .param("ids", "1", "2"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск всех Profiles с некорректными id, ошибка")
    void readAll_shouldReturnBadRequestForInvalidIds() throws Exception {
        when(service.findAllById(anyList())).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.get("/profile/read/all")
                        .param("ids", "invalid", "2"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }
}
