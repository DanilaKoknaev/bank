package com.bank.profile.controller;

import com.bank.profile.dto.AccountDetailsIdDto;
import com.bank.profile.service.AccountDetailsIdService;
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

@WebMvcTest(AccountDetailsIdController.class)
class AccountDetailsIdControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountDetailsIdService service;

    @Test
    void read_shouldReturnAccountDetailsId() throws Exception {
        Long id = 1L;
        AccountDetailsIdDto dto = new AccountDetailsIdDto();

        when(service.findById(id)).thenReturn(dto);

        mockMvc.perform(get("/account/details/read/{id}", id))
                .andExpect(status().isOk());
    }

    @Test
    void create_shouldReturnAccountDetailsId() throws Exception {
        AccountDetailsIdDto dto = new AccountDetailsIdDto();
        when(service.save(dto)).thenReturn(dto);

        mockMvc.perform(post("/account/details/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void update_shouldReturnAccountDetailsId() throws Exception {
        Long id = 1L;
        AccountDetailsIdDto dto = new AccountDetailsIdDto();
        when(service.update(id, dto)).thenReturn(dto);

        mockMvc.perform(put("/account/details/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void readAll_shouldReturnAccountDetailsIds() throws Exception {
        List<AccountDetailsIdDto> dtos = List.of(new AccountDetailsIdDto());
        when(service.findAllById(List.of(1L, 2L))).thenReturn(dtos);

        mockMvc.perform(get("/account/details/read/all")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk());
    }
}
