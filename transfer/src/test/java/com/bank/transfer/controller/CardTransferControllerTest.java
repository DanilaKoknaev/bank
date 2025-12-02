package com.bank.transfer.controller;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.service.CardTransferService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CardTransferController.class)
class CardTransferControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CardTransferService service;

    @Test
    @DisplayName("Чтение всех переводов по карте по списку id, успешно")
    void readAll_ShouldReturnListOfTransfers() throws Exception {
        List<Long> ids = Arrays.asList(1L, 2L);
        CardTransferDto dto1 = new CardTransferDto(
                1L,
                1234567890123456L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        CardTransferDto dto2 = new CardTransferDto(
                2L,
                7890123456789012L,
                BigDecimal.valueOf(2000),
                "Transfer",
                2L
        );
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
    @DisplayName("Чтение всех переводов по карте без параметров ids, ошибка")
    void readAll_WithoutIds_ShouldReturnInternalServerError() throws Exception {
        mockMvc.perform(get("/card/read/all"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("Требуемый параметр запроса 'ids' " +
                        "для параметра метода типа List не представлен"));
    }

    @Test
    @DisplayName("Поиск перевода по карте по id, успешно")
    void read_ShouldReturnTransfer() throws Exception {
        Long id = 1L;
        CardTransferDto expected = new CardTransferDto(
                id,
                1234567890123456L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );

        when(service.findById(id)).thenReturn(expected);

        mockMvc.perform(get("/card/read/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.cardNumber").value(1234567890123456L))
                .andExpect(jsonPath("$.amount").value(1000))
                .andExpect(jsonPath("$.purpose").value("Payment"));

        verify(service, times(1)).findById(id);
    }

    @Test
    @DisplayName("Поиск перевода по карте по несуществующему id, ошибка")
    void read_WithNonExistentId_ShouldThrowException() throws Exception {
        Long id = 999L;

        when(service.findById(id))
                .thenThrow(new EntityNotFoundException("Не найден перевод по номеру карты с ID " + id));

        mockMvc.perform(get("/card/read/{id}", id))
                .andExpect(status().isNotFound());

        verify(service, times(1)).findById(id);
    }

    @Test
    @DisplayName("Создание нового перевода по карте, успешно")
    void create_ShouldCreateTransfer() throws Exception {
        CardTransferDto input = new CardTransferDto(
                null,
                1234567890123456L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        CardTransferDto expected = new CardTransferDto(
                1L,
                1234567890123456L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );

        when(service.save(any(CardTransferDto.class))).thenReturn(expected);

        mockMvc.perform(post("/card/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.cardNumber").value(1234567890123456L))
                .andExpect(jsonPath("$.amount").value(1000))
                .andExpect(jsonPath("$.purpose").value("Payment"));

        verify(service, times(1)).save(any(CardTransferDto.class));
    }


    @Test
    @DisplayName("Обновление существующего перевода по карте, успешно")
    void update_ShouldUpdateTransfer() throws Exception {
        Long id = 1L;
        CardTransferDto input = new CardTransferDto(
                null,
                1234567890123456L,
                BigDecimal.valueOf(1500),
                "Updated Payment",
                1L
        );
        CardTransferDto expected = new CardTransferDto(
                id,
                1234567890123456L,
                BigDecimal.valueOf(1500),
                "Updated Payment",
                1L
        );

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

    @Test
    @DisplayName("Обновление несуществующего перевода по карте, ошибка")
    void update_WithNonExistentId_ShouldThrowException() throws Exception {
        Long id = 999L;
        CardTransferDto input = new CardTransferDto(
                null,
                1234567890123456L,
                BigDecimal.valueOf(1500),
                "Updated Payment",
                1L
        );

        when(service.update(eq(id), any(CardTransferDto.class)))
                .thenThrow(new EntityNotFoundException("Не найден перевод по номеру карты с ID " + id));

        mockMvc.perform(put("/card/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isNotFound());

        verify(service, times(1)).update(eq(id), any(CardTransferDto.class));
    }

    @Test
    @DisplayName("Обновление перевода по карте с некорректным форматом id, ошибка")
    void update_WithInvalidIdFormat_ShouldReturnBadRequest() throws Exception {
        mockMvc.perform(put("/card/update/{id}", "not-a-number")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Поиск перевода по карте с некорректным форматом id, ошибка")
    void read_WithInvalidIdFormat_ShouldReturnBadRequest() throws Exception {
        mockMvc.perform(get("/card/read/{id}", "not-a-number"))
                .andExpect(status().isBadRequest());
    }
}