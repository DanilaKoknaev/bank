package com.bank.transfer.mapper;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.entity.CardTransferEntity;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CardTransferMapperTest {

    private final CardTransferMapper mapper = Mappers.getMapper(CardTransferMapper.class);

    @Test
    void toEntity_ShouldMapDtoToEntityAndIgnoreId() {
        CardTransferDto dto = new CardTransferDto(
                1L,
                1234567890123456L,
                BigDecimal.valueOf(1500.50),
                "Оплата товара",
                456L
        );

        CardTransferEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
        assertEquals(dto.getCardNumber(), entity.getCardNumber());
        assertEquals(dto.getAmount(), entity.getAmount());
        assertEquals(dto.getPurpose(), entity.getPurpose());
        assertEquals(dto.getAccountDetailsId(), entity.getAccountDetailsId());
    }

    @Test
    void toDto_ShouldMapEntityToDto() {
        CardTransferEntity entity = new CardTransferEntity(
                2L,
                9876543210987654L,
                BigDecimal.valueOf(2500.75),
                "Перевод другу",
                789L
        );

        CardTransferDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getCardNumber(), dto.getCardNumber());
        assertEquals(entity.getAmount(), dto.getAmount());
        assertEquals(entity.getPurpose(), dto.getPurpose());
        assertEquals(entity.getAccountDetailsId(), dto.getAccountDetailsId());
    }

    @Test
    void mergeToEntity_ShouldMergeDtoToExistingEntityAndIgnoreId() {
        CardTransferDto dto = new CardTransferDto(
                999L,
                1111222233334444L,
                BigDecimal.valueOf(3000.00),
                "Обновленный перевод",
                999L
        );

        CardTransferEntity existingEntity = new CardTransferEntity(
                5L,
                5555666677778888L,
                BigDecimal.valueOf(1000.00),
                "Старый перевод",
                111L
        );

        CardTransferEntity result = mapper.mergeToEntity(dto, existingEntity);

        assertNotNull(result);
        assertEquals(5L, result.getId());
        assertEquals(dto.getCardNumber(), result.getCardNumber());
        assertEquals(dto.getAmount(), result.getAmount());
        assertEquals(dto.getPurpose(), result.getPurpose());
        assertEquals(dto.getAccountDetailsId(), result.getAccountDetailsId());
    }

    @Test
    void toDtoList_ShouldMapEntityListToDtoList() {
        CardTransferEntity entity1 = new CardTransferEntity(
                1L,
                1111222233334444L,
                BigDecimal.valueOf(1000.00),
                "Первый перевод",
                123L
        );
        CardTransferEntity entity2 = new CardTransferEntity(
                2L,
                5555666677778888L,
                BigDecimal.valueOf(2000.00),
                "Второй перевод",
                456L
        );
        CardTransferEntity entity3 = new CardTransferEntity(
                3L,
                9999888877776666L,
                BigDecimal.valueOf(3000.00),
                "Третий перевод",
                789L
        );

        List<CardTransferEntity> entities = Arrays.asList(entity1, entity2, entity3);

        List<CardTransferDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertEquals(3, dtos.size());

        assertEquals(entity1.getId(), dtos.get(0).getId());
        assertEquals(entity1.getCardNumber(), dtos.get(0).getCardNumber());
        assertEquals(entity1.getAmount(), dtos.get(0).getAmount());
        assertEquals(entity1.getPurpose(), dtos.get(0).getPurpose());

        assertEquals(entity2.getId(), dtos.get(1).getId());
        assertEquals(entity3.getId(), dtos.get(2).getId());
    }

    @Test
    void toDtoList_WithEmptyList_ShouldReturnEmptyList() {
        List<CardTransferEntity> entities = Arrays.asList();

        List<CardTransferDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }

    @Test
    void toDtoList_WithNullList_ShouldReturnNull() {
        List<CardTransferDto> dtos = mapper.toDtoList(null);

        assertNull(dtos);
    }

    @Test
    void toEntity_WithNullDto_ShouldReturnNull() {
        CardTransferEntity entity = mapper.toEntity(null);

        assertNull(entity);
    }

    @Test
    void toDto_WithNullEntity_ShouldReturnNull() {
        CardTransferDto dto = mapper.toDto(null);

        assertNull(dto);
    }
}