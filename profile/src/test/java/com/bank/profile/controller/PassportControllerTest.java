package com.bank.profile.controller;

import com.bank.profile.dto.PassportDto;
import com.bank.profile.service.PassportService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PassportController.class)
class PassportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PassportService service;

    @Test
    void read_shouldReturnPassport() throws Exception {
        Long id = 1L;
        PassportDto dto = new PassportDto();

        when(service.findById(id)).thenReturn(dto);

        mockMvc.perform(get("/passport/read/{id}", id))
                .andExpect(status().isOk());
    }

    @Test
    void create_shouldReturnPassport() throws Exception {
        PassportDto dto = new PassportDto();
        when(service.save(dto)).thenReturn(dto);

        mockMvc.perform(post("/passport/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void update_shouldReturnPassport() throws Exception {
        Long id = 1L;
        PassportDto dto = new PassportDto();
        when(service.update(id, dto)).thenReturn(dto);

        mockMvc.perform(put("/passport/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void readAll_shouldReturnPassports() throws Exception {
        List<PassportDto> dtos = List.of(new PassportDto());
        when(service.findAllById(List.of(1L, 2L))).thenReturn(dtos);

        mockMvc.perform(get("/passport/read/all")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk());
    }
}
