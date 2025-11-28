package com.bank.profile.controller;

import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.service.RegistrationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RegistrationController.class)
class RegistrationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RegistrationService service;

    @Test
    void read_shouldReturnRegistration() throws Exception {
        Long id = 1L;
        RegistrationDto dto = new RegistrationDto();

        when(service.findById(id)).thenReturn(dto);

        mockMvc.perform(get("/registration/read/{id}", id))
                .andExpect(status().isOk());
    }

    @Test
    void create_shouldReturnRegistration() throws Exception {
        RegistrationDto dto = new RegistrationDto();
        when(service.save(dto)).thenReturn(dto);

        mockMvc.perform(post("/registration/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void update_shouldReturnRegistration() throws Exception {
        Long id = 1L;
        RegistrationDto dto = new RegistrationDto();
        when(service.update(id, dto)).thenReturn(dto);

        mockMvc.perform(put("/registration/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void readAll_shouldReturnAllRegistrations() throws Exception {
        List<RegistrationDto> dtos = List.of(new RegistrationDto());
        when(service.findAllById(List.of(1L, 2L))).thenReturn(dtos);

        mockMvc.perform(get("/registration/read/all")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk());
    }
}
