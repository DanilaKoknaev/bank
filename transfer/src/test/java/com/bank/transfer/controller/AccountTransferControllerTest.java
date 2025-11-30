package com.bank.transfer.controller;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.service.AccountTransferService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountTransferController.class)
class AccountTransferControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AccountTransferService service;

    @Test
    void readAll_ShouldReturnListOfTransfers() throws Exception {
        List<Long> ids = Arrays.asList(1L, 2L);
        AccountTransferDto dto1 = new AccountTransferDto(1L, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferDto dto2 = new AccountTransferDto(2L, 789012L, BigDecimal.valueOf(2000), "Transfer", 2L);
        List<AccountTransferDto> expected = Arrays.asList(dto1, dto2);

        when(service.findAllById(ids)).thenReturn(expected);

        mockMvc.perform(get("/account/read/all")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].accountNumber").value(123456L))
                .andExpect(jsonPath("$[1].id").value(2L))
                .andExpect(jsonPath("$[1].accountNumber").value(789012L));

        verify(service, times(1)).findAllById(ids);
    }

    @Test
    void read_ShouldReturnTransfer() throws Exception {
        Long id = 1L;
        AccountTransferDto expected = new AccountTransferDto(id, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);

        when(service.findById(id)).thenReturn(expected);

        mockMvc.perform(get("/account/read/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.accountNumber").value(123456L))
                .andExpect(jsonPath("$.amount").value(1000))
                .andExpect(jsonPath("$.purpose").value("Payment"));

        verify(service, times(1)).findById(id);
    }

    @Test
    void create_ShouldCreateTransfer() throws Exception {
        AccountTransferDto input = new AccountTransferDto(null, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferDto expected = new AccountTransferDto(1L, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);

        when(service.save(any(AccountTransferDto.class))).thenReturn(expected);

        mockMvc.perform(post("/account/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.accountNumber").value(123456L))
                .andExpect(jsonPath("$.amount").value(1000));

        verify(service, times(1)).save(any(AccountTransferDto.class));
    }

    @Test
    void update_ShouldUpdateTransfer() throws Exception {
        Long id = 1L;
        AccountTransferDto input = new AccountTransferDto(null, 123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        AccountTransferDto expected = new AccountTransferDto(id, 123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);

        when(service.update(eq(id), any(AccountTransferDto.class))).thenReturn(expected);

        mockMvc.perform(put("/account/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.amount").value(1500))
                .andExpect(jsonPath("$.purpose").value("Updated Payment"));

        verify(service, times(1)).update(eq(id), any(AccountTransferDto.class));
    }
}