package com.bank.profile.controller;

import com.bank.profile.dto.ActualRegistrationDto;
import com.bank.profile.service.ActualRegistrationService;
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

@WebMvcTest(ActualRegistrationController.class)
class ActualRegistrationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ActualRegistrationService service;

    @Test
    void read_shouldReturnActualRegistration() throws Exception {
        Long id = 1L;
        ActualRegistrationDto dto = new ActualRegistrationDto();

        when(service.findById(id)).thenReturn(dto);

        mockMvc.perform(get("/actual/registration/read/{id}", id))
                .andExpect(status().isOk());
    }

    @Test
    void create_shouldReturnActualRegistration() throws Exception {
        ActualRegistrationDto dto = new ActualRegistrationDto();
        when(service.save(dto)).thenReturn(dto);

        mockMvc.perform(post("/actual/registration/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void update_shouldReturnActualRegistration() throws Exception {
        Long id = 1L;
        ActualRegistrationDto dto = new ActualRegistrationDto();
        when(service.update(id, dto)).thenReturn(dto);

        mockMvc.perform(put("/actual/registration/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void readAll_shouldReturnAllActualRegistration() throws Exception {
        List<ActualRegistrationDto> dtos = List.of(new ActualRegistrationDto());
        when(service.findAllById(List.of(1L, 2L))).thenReturn(dtos);

        mockMvc.perform(get("/actual/registration/read/all")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk());
    }
}
