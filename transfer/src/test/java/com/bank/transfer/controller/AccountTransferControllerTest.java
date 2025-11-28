package com.bank.transfer.controller;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.service.AccountTransferService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountTransferControllerTest {

    @Mock
    private AccountTransferService service;

    @InjectMocks
    private AccountTransferController controller;

    @Test
    void readAll_ShouldReturnListOfTransfers() {
        List<Long> ids = Arrays.asList(1L, 2L);
        AccountTransferDto dto1 = new AccountTransferDto(1L, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferDto dto2 = new AccountTransferDto(2L, 789012L, BigDecimal.valueOf(2000), "Transfer", 2L);
        List<AccountTransferDto> expected = Arrays.asList(dto1, dto2);

        when(service.findAllById(ids)).thenReturn(expected);

        ResponseEntity<List<AccountTransferDto>> response = controller.readAll(ids);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expected, response.getBody());
        verify(service, times(1)).findAllById(ids);
    }


    @Test
    void read_ShouldReturnTransfer() {
        Long id = 1L;
        AccountTransferDto expected = new AccountTransferDto(id, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        when(service.findById(id)).thenReturn(expected);

        AccountTransferDto result = controller.read(id);

        assertEquals(expected, result);
        verify(service, times(1)).findById(id);
    }

    @Test
    void create_ShouldCreateTransfer() {
        AccountTransferDto input = new AccountTransferDto(null, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        AccountTransferDto expected = new AccountTransferDto(1L, 123456L, BigDecimal.valueOf(1000), "Payment", 1L);
        when(service.save(input)).thenReturn(expected);

        ResponseEntity<AccountTransferDto> response = controller.create(input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expected, response.getBody());
        verify(service, times(1)).save(input);
    }

    @Test
    void update_ShouldUpdateTransfer() {
        Long id = 1L;
        AccountTransferDto input = new AccountTransferDto(null, 123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        AccountTransferDto expected = new AccountTransferDto(id, 123456L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        when(service.update(id, input)).thenReturn(expected);

        ResponseEntity<AccountTransferDto> response = controller.update(id, input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expected, response.getBody());
        verify(service, times(1)).update(id, input);
    }
}