package com.bank.transfer.controller;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.service.PhoneTransferService;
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

@WebMvcTest(PhoneTransferController.class)
class PhoneTransferControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PhoneTransferService service;
// TODO на каждый метод пишется по 2 теста - с позитивным и негативным сценарием

    // TODO добавь @DisplayName() с понятным описанием теста на русском по типу:
    //  "Поиск по id, успешно", "Поиск по несуществующему id, ошибка"
    @Test
    void readAll_ShouldReturnListOfTransfers() throws Exception {
        List<Long> ids = Arrays.asList(1L, 2L);
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        PhoneTransferDto dto1 = new PhoneTransferDto(1L, 79123456789L, BigDecimal.valueOf(1000), "Payment", 1L);
        PhoneTransferDto dto2 = new PhoneTransferDto(2L, 79098765432L, BigDecimal.valueOf(2000), "Transfer", 2L);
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
    void read_ShouldReturnTransfer() throws Exception {
        Long id = 1L;
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        PhoneTransferDto expected = new PhoneTransferDto(id, 79123456789L, BigDecimal.valueOf(1000), "Payment", 1L);

        when(service.findById(id)).thenReturn(expected);

        mockMvc.perform(get("/phone/read/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.phoneNumber").value(79123456789L))
                .andExpect(jsonPath("$.amount").value(1000));

        verify(service, times(1)).findById(id);
    }

    @Test
    void create_ShouldCreateTransfer() throws Exception {
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        PhoneTransferDto input = new PhoneTransferDto(null, 79123456789L, BigDecimal.valueOf(1000), "Payment", 1L);
        PhoneTransferDto expected = new PhoneTransferDto(1L, 79123456789L, BigDecimal.valueOf(1000), "Payment", 1L);

        when(service.save(any(PhoneTransferDto.class))).thenReturn(expected);

        mockMvc.perform(post("/phone/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.phoneNumber").value(79123456789L));

        verify(service, times(1)).save(any(PhoneTransferDto.class));
    }

    @Test
    void update_ShouldUpdateTransfer() throws Exception {
        Long id = 1L;
        // TODO разбей строки, чтобы не выходить за пределы стандартного экрана
        PhoneTransferDto input = new PhoneTransferDto(null, 79123456789L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        PhoneTransferDto expected = new PhoneTransferDto(id, 79123456789L, BigDecimal.valueOf(1500), "Updated Payment", 1L);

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
}