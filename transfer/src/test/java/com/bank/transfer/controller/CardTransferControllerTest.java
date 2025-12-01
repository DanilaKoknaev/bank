package com.bank.transfer.controller;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.service.CardTransferService;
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
// TODO разверни импорты
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CardTransferController.class)
class CardTransferControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CardTransferService service;
// TODO на каждый метод пишется по 2 теста - с позитивным и негативным сценарием

    // TODO добавь @DisplayName() с понятным описанием теста на русском по типу:
    //  "Поиск по id, успешно", "Поиск по несуществующему id, ошибка"
    @Test
    void readAll_ShouldReturnListOfTransfers() throws Exception {
        List<Long> ids = Arrays.asList(1L, 2L);
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        CardTransferDto dto1 = new CardTransferDto(1L, 1234567890123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        CardTransferDto dto2 = new CardTransferDto(2L, 7890123456789012L, BigDecimal.valueOf(2000), "Transfer", 2L);
        List<CardTransferDto> expected = Arrays.asList(dto1, dto2);

        when(service.findAllById(ids)).thenReturn(expected);

        mockMvc.perform(get("/card/read/all")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].cardNumber").value(1234567890123456L))
                .andExpect(jsonPath("$[1].id").value(2L))
                .andExpect(jsonPath("$[1].cardNumber").value(7890123456789012L));

        verify(service, times(1)).findAllById(ids);
    }

    @Test
    void read_ShouldReturnTransfer() throws Exception {
        Long id = 1L;
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        CardTransferDto expected = new CardTransferDto(id, 1234567890123456L, BigDecimal.valueOf(1000), "Payment", 1L);

        when(service.findById(id)).thenReturn(expected);

        mockMvc.perform(get("/card/read/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.cardNumber").value(1234567890123456L))
                .andExpect(jsonPath("$.amount").value(1000));

        verify(service, times(1)).findById(id);
    }

    @Test
    void create_ShouldCreateTransfer() throws Exception {
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        CardTransferDto input = new CardTransferDto(null, 1234567890123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        CardTransferDto expected = new CardTransferDto(1L, 1234567890123456L, BigDecimal.valueOf(1000), "Payment", 1L);

        when(service.save(any(CardTransferDto.class))).thenReturn(expected);

        mockMvc.perform(post("/card/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.cardNumber").value(1234567890123456L));

        verify(service, times(1)).save(any(CardTransferDto.class));
    }

    @Test
    void update_ShouldUpdateTransfer() throws Exception {
        Long id = 1L;
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        CardTransferDto input = new CardTransferDto(null, 1234567890123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        CardTransferDto expected = new CardTransferDto(id, 1234567890123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);

        when(service.update(eq(id), any(CardTransferDto.class))).thenReturn(expected);

        mockMvc.perform(put("/card/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.amount").value(1500))
                .andExpect(jsonPath("$.purpose").value("Updated Payment"));

        verify(service, times(1)).update(eq(id), any(CardTransferDto.class));
    }
}