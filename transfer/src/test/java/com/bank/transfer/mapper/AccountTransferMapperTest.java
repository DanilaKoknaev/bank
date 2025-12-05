package com.bank.transfer.mapper;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.entity.AccountTransferEntity;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


class AccountTransferMapperTest {

    private final AccountTransferMapper mapper = Mappers.getMapper(AccountTransferMapper.class);

    @Test
    void toEntity_ShouldMapDtoToEntityAndIgnoreId() {
        AccountTransferDto dto = new AccountTransferDto(
                1L,
                702810500000012345L,
                BigDecimal.valueOf(10000.75),
                "Оплата ипотеки",
                123L
        );

        AccountTransferEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
        assertEquals(dto.getAccountNumber(), entity.getAccountNumber());
        assertEquals(dto.getAmount(), entity.getAmount());
        assertEquals(dto.getPurpose(), entity.getPurpose());
        assertEquals(dto.getAccountDetailsId(), entity.getAccountDetailsId());
    }

    @Test
    void toDto_ShouldMapEntityToDto() {
        AccountTransferEntity entity = new AccountTransferEntity(
                5L,
                702810600000054321L,
                BigDecimal.valueOf(15000.25),
                "Зарплата",
                456L
        );

        AccountTransferDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getAccountNumber(), dto.getAccountNumber());
        assertEquals(entity.getAmount(), dto.getAmount());
        assertEquals(entity.getPurpose(), dto.getPurpose());
        assertEquals(entity.getAccountDetailsId(), dto.getAccountDetailsId());
    }

    @Test
    void mergeToEntity_ShouldMergeDtoToExistingEntityAndIgnoreId() {
        AccountTransferDto dto = new AccountTransferDto(
                999L,
                702810700000098765L,
                BigDecimal.valueOf(20000.00),
                "Обновленный перевод между счетами",
                789L
        );

        AccountTransferEntity existingEntity = new AccountTransferEntity(
                15L,
                702810800000011111L,
                BigDecimal.valueOf(5000.00),
                "Старый перевод",
                222L
        );

        AccountTransferEntity result = mapper.mergeToEntity(dto, existingEntity);

        assertNotNull(result);
        assertEquals(15L, result.getId());
        assertEquals(dto.getAccountNumber(), result.getAccountNumber());
        assertEquals(dto.getAmount(), result.getAmount());
        assertEquals(dto.getPurpose(), result.getPurpose());
        assertEquals(dto.getAccountDetailsId(), result.getAccountDetailsId());
    }

    @Test
    void toDtoList_ShouldMapEntityListToDtoList() {
        AccountTransferEntity entity1 = new AccountTransferEntity(
                1L,
                702810100000011111L,
                BigDecimal.valueOf(1000.00),
                "Первый перевод",
                101L
        );
        AccountTransferEntity entity2 = new AccountTransferEntity(
                2L,
                702810200000022222L,
                BigDecimal.valueOf(2000.00),
                "Второй перевод",
                102L
        );
        AccountTransferEntity entity3 = new AccountTransferEntity(
                3L,
                702810300000033333L,
                BigDecimal.valueOf(3000.00),
                "Третий перевод",
                103L
        );

        List<AccountTransferEntity> entities = Arrays.asList(entity1, entity2, entity3);

        List<AccountTransferDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertEquals(3, dtos.size());

        assertEquals(entity1.getId(), dtos.get(0).getId());
        assertEquals(entity1.getAccountNumber(), dtos.get(0).getAccountNumber());
        assertEquals(entity1.getAmount(), dtos.get(0).getAmount());
        assertEquals(entity1.getPurpose(), dtos.get(0).getPurpose());

        assertEquals(entity2.getId(), dtos.get(1).getId());
        assertEquals(entity3.getId(), dtos.get(2).getId());
    }

    @Test
    void toDtoList_WithEmptyList_ShouldReturnEmptyList() {
        List<AccountTransferEntity> entities = Arrays.asList();

        List<AccountTransferDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }

    @Test
    void toDtoList_WithNullList_ShouldReturnNull() {
        List<AccountTransferDto> dtos = mapper.toDtoList(null);

        assertNull(dtos);
    }

    @Test
    void toEntity_WithNullDto_ShouldReturnNull() {
        AccountTransferEntity entity = mapper.toEntity(null);

        assertNull(entity);
    }

    @Test
    void toDto_WithNullEntity_ShouldReturnNull() {
        AccountTransferDto dto = mapper.toDto(null);

        assertNull(dto);
    }

    @Test
    void mergeToEntity_WithNullDto_ShouldReturnTargetEntity() {
        AccountTransferEntity existingEntity = new AccountTransferEntity(
                1L,
                702810100000011111L,
                BigDecimal.valueOf(1000.00),
                "Тестовый перевод",
                101L
        );

        AccountTransferEntity result = mapper.mergeToEntity(null, existingEntity);

        assertNotNull(result);
        assertEquals(existingEntity.getId(), result.getId());
        assertEquals(existingEntity.getAccountNumber(), result.getAccountNumber());
        assertEquals(existingEntity.getAmount(), result.getAmount());
        assertEquals(existingEntity.getPurpose(), result.getPurpose());
    }

    @Test
    void toEntity_WithZeroValues_ShouldMapCorrectly() {
        AccountTransferDto dto = new AccountTransferDto(
                1L,
                0L,
                BigDecimal.ZERO,
                "",
                0L
        );

        AccountTransferEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
        assertEquals(0L, entity.getAccountNumber());
        assertEquals(BigDecimal.ZERO, entity.getAmount());
        assertEquals("", entity.getPurpose());
        assertEquals(0L, entity.getAccountDetailsId());
    }
}