package com.bank.profile.controller;

import com.bank.profile.dto.ProfileDto;
import com.bank.profile.service.ProfileService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProfileController.class)
class ProfileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProfileService service;

    @Test
    void read_shouldReturnProfile() throws Exception {
        ProfileDto dto = new ProfileDto();
        when(service.findById(1L)).thenReturn(dto);

        mockMvc.perform(get("/profile/read/{id}", 1L))
                .andExpect(status().isOk());
    }

    @Test
    void create_shouldReturnProfile() throws Exception {
        ProfileDto dto = new ProfileDto();
        when(service.save(any(ProfileDto.class))).thenReturn(dto);

        mockMvc.perform(post("/profile/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void update_shouldReturnProfile() throws Exception {
        ProfileDto dto = new ProfileDto();
        when(service.update(eq(1L), any(ProfileDto.class))).thenReturn(dto);

        mockMvc.perform(put("/profile/update/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void readAll_shouldReturnProfiles() throws Exception {
        ProfileDto dto = new ProfileDto();
        when(service.findAllById(List.of(1L, 2L))).thenReturn(List.of(dto));

        mockMvc.perform(get("/profile/read/all")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk());
    }
}