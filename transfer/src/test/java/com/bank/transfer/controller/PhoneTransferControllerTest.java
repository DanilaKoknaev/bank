package com.bank.transfer.controller;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.service.PhoneTransferService;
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

@WebMvcTest(PhoneTransferController.class)
class PhoneTransferControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PhoneTransferService service;

    @Test
    @DisplayName("Чтение всех переводов по телефону по списку id, успешно")
    void readAll_ShouldReturnListOfTransfers() throws Exception {
        List<Long> ids = Arrays.asList(1L, 2L);
        PhoneTransferDto dto1 = new PhoneTransferDto(
                1L,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        PhoneTransferDto dto2 = new PhoneTransferDto(
                2L,
                79098765432L,
                BigDecimal.valueOf(2000),
                "Transfer",
                2L
        );
        List<PhoneTransferDto> expected = Arrays.asList(dto1, dto2);

        when(service.findAllById(ids)).thenReturn(expected);

        mockMvc.perform(get("/phone/read/all")
                        .param("ids", "1", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].phoneNumber").value(79123456789L))
                .andExpect(jsonPath("$[1].id").value(2L))
                .andExpect(jsonPath("$[1].phoneNumber").value(79098765432L));

        verify(service, times(1)).findAllById(ids);
    }

    @Test
    @DisplayName("Чтение всех переводов по телефону без параметров ids, ошибка")
    void readAll_WithoutIds_ShouldReturnInternalServerError() throws Exception {
        mockMvc.perform(get("/phone/read/all"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("Required request parameter 'ids' " +
                        "for method parameter type List is not present"));
    }

    @Test
    @DisplayName("Поиск перевода по телефону по id, успешно")
    void read_ShouldReturnTransfer() throws Exception {
        Long id = 1L;
        PhoneTransferDto expected = new PhoneTransferDto(
                id,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );

        when(service.findById(id)).thenReturn(expected);

        mockMvc.perform(get("/phone/read/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.phoneNumber").value(79123456789L))
                .andExpect(jsonPath("$.amount").value(1000))
                .andExpect(jsonPath("$.purpose").value("Payment"));

        verify(service, times(1)).findById(id);
    }

    @Test
    @DisplayName("Поиск перевода по телефону по несуществующему id, ошибка")
    void read_WithNonExistentId_ShouldThrowException() throws Exception {
        Long id = 999L;

        when(service.findById(id))
                .thenThrow(new EntityNotFoundException("Не найден перевод по номеру телефона с ID " + id));

        mockMvc.perform(get("/phone/read/{id}", id))
                .andExpect(status().isNotFound());

        verify(service, times(1)).findById(id);
    }

    @Test
    @DisplayName("Создание нового перевода по телефону, успешно")
    void create_ShouldCreateTransfer() throws Exception {
        PhoneTransferDto input = new PhoneTransferDto(
                null,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );
        PhoneTransferDto expected = new PhoneTransferDto(
                1L,
                79123456789L,
                BigDecimal.valueOf(1000),
                "Payment",
                1L
        );

        when(service.save(any(PhoneTransferDto.class))).thenReturn(expected);

        mockMvc.perform(post("/phone/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.phoneNumber").value(79123456789L))
                .andExpect(jsonPath("$.amount").value(1000))
                .andExpect(jsonPath("$.purpose").value("Payment"));

        verify(service, times(1)).save(any(PhoneTransferDto.class));
    }

    @Test
    @DisplayName("Обновление существующего перевода по телефону, успешно")
    void update_ShouldUpdateTransfer() throws Exception {
        Long id = 1L;
        PhoneTransferDto input = new PhoneTransferDto(
                null,
                79123456789L,
                BigDecimal.valueOf(1500),
                "Updated Payment",
                1L
        );
        PhoneTransferDto expected = new PhoneTransferDto(
                id,
                79123456789L,
                BigDecimal.valueOf(1500),
                "Updated Payment",
                1L
        );

        when(service.update(eq(id), any(PhoneTransferDto.class))).thenReturn(expected);

        mockMvc.perform(put("/phone/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.amount").value(1500))
                .andExpect(jsonPath("$.purpose").value("Updated Payment"));

        verify(service, times(1)).update(eq(id), any(PhoneTransferDto.class));
    }

    @Test
    @DisplayName("Обновление несуществующего перевода по телефону, ошибка")
    void update_WithNonExistentId_ShouldThrowException() throws Exception {
        Long id = 999L;
        PhoneTransferDto input = new PhoneTransferDto(
                null,
                79123456789L,
                BigDecimal.valueOf(1500),
                "Updated Payment",
                1L
        );

        when(service.update(eq(id), any(PhoneTransferDto.class)))
                .thenThrow(new EntityNotFoundException("Не найден перевод по номеру телефона с ID " + id));

        mockMvc.perform(put("/phone/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isNotFound());

        verify(service, times(1)).update(eq(id), any(PhoneTransferDto.class));
    }

    @Test
    @DisplayName("Поиск перевода по телефону с некорректным форматом id, ошибка")
    void read_WithInvalidIdFormat_ShouldReturnBadRequest() throws Exception {
        mockMvc.perform(get("/phone/read/{id}", "not-a-number"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Обновление перевода по телефону с некорректным форматом id, ошибка")
    void update_WithInvalidIdFormat_ShouldReturnBadRequest() throws Exception {
        mockMvc.perform(put("/phone/update/{id}", "not-a-number")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }
}