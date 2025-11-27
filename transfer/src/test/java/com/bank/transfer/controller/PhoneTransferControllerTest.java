package com.bank.transfer.controller;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.service.PhoneTransferService;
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
class PhoneTransferControllerTest {

    @Mock
    private PhoneTransferService service;

    @InjectMocks
    private PhoneTransferController controller;

    @Test
    void readAll_ShouldReturnListOfTransfers() {
        List<Long> ids = Arrays.asList(1L, 2L);
        PhoneTransferDto dto1 = new PhoneTransferDto(1L, 79123456789L, BigDecimal.valueOf(1000), "Payment", 1L);
        PhoneTransferDto dto2 = new PhoneTransferDto(2L, 79098765432L, BigDecimal.valueOf(2000), "Transfer", 2L);
        List<PhoneTransferDto> expected = Arrays.asList(dto1, dto2);

        when(service.findAllById(ids)).thenReturn(expected);

        ResponseEntity<List<PhoneTransferDto>> response = controller.readAll(ids);

        assertEquals(expected, response.getBody());
        verify(service, times(1)).findAllById(ids);
    }

    @Test
    void read_ShouldReturnTransfer() {
        Long id = 1L;
        PhoneTransferDto expected = new PhoneTransferDto(id, 79123456789L, BigDecimal.valueOf(1000), "Payment", 1L);
        when(service.findById(id)).thenReturn(expected);

        PhoneTransferDto result = controller.read(id);

        assertEquals(expected, result);
        verify(service, times(1)).findById(id);
    }

    @Test
    void create_ShouldCreateTransfer() {
        PhoneTransferDto input = new PhoneTransferDto(null, 79123456789L, BigDecimal.valueOf(1000), "Payment", 1L);
        PhoneTransferDto expected = new PhoneTransferDto(1L, 79123456789L, BigDecimal.valueOf(1000), "Payment", 1L);
        when(service.save(input)).thenReturn(expected);

        ResponseEntity<PhoneTransferDto> response = controller.create(input);

        assertEquals(expected, response.getBody());
        verify(service, times(1)).save(input);
    }

    @Test
    void update_ShouldUpdateTransfer() {
        Long id = 1L;
        PhoneTransferDto input = new PhoneTransferDto(null, 79123456789L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        PhoneTransferDto expected = new PhoneTransferDto(id, 79123456789L, BigDecimal.valueOf(1500), "Updated Payment", 1L);
        when(service.update(id, input)).thenReturn(expected);

        ResponseEntity<PhoneTransferDto> response = controller.update(id, input);

        assertEquals(expected, response.getBody());
        verify(service, times(1)).update(id, input);
    }
}