package com.bank.transfer.controller;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.service.CardTransferService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CardTransferControllerTest {

    @Mock
    private CardTransferService service;

    @InjectMocks
    private CardTransferController controller;

    @Test
    void readAll_ShouldReturnListOfTransfers() {
        List<Long> ids = Arrays.asList(1L, 2L);
        CardTransferDto dto1 = new CardTransferDto(1L, 1234567890123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        CardTransferDto dto2 = new CardTransferDto(2L, 7890123456789012L, BigDecimal.valueOf(2000), "Transfer", 2L);
        List<CardTransferDto> expected = Arrays.asList(dto1, dto2);

        when(service.findAllById(ids)).thenReturn(expected);

        ResponseEntity<List<CardTransferDto>> response = controller.readAll(ids);

        assertEquals(expected, response.getBody());
        verify(service, times(1)).findAllById(ids);
    }

    @Test
    void read_ShouldReturnTransfer() {
        Long id = 1L;
        CardTransferDto expected = new CardTransferDto(id, 1234567890123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        when(service.findById(id)).thenReturn(expected);

        CardTransferDto result = controller.read(id);

        assertEquals(expected, result);
        verify(service, times(1)).findById(id);
    }

    @Test
    void create_ShouldCreateTransfer() {
        CardTransferDto input = new CardTransferDto(null, 1234567890123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        CardTransferDto expected = new CardTransferDto(1L, 1234567890123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        when(service.save(input)).thenReturn(expected);

        ResponseEntity<CardTransferDto> response = controller.create(input);

        assertEquals(expected, response.getBody());
        verify(service, times(1)).save(input);
    }

    @Test
    void update_ShouldUpdateTransfer() {
        Long id = 1L;
        CardTransferDto input = new CardTransferDto(null, 1234567890123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        CardTransferDto expected = new CardTransferDto(id, 1234567890123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        when(service.update(id, input)).thenReturn(expected);
        ResponseEntity<CardTransferDto> response = controller.update(id, input);

        assertEquals(expected, response.getBody());
        verify(service, times(1)).update(id, input);
    }
}