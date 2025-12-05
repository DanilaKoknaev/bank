package com.bank.transfer.mapper;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entity.PhoneTransferEntity;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PhoneTransferMapperTest {

    private final PhoneTransferMapper mapper = Mappers.getMapper(PhoneTransferMapper.class);

    @Test
    void toEntity_ShouldMapDtoToEntityAndIgnoreId() {
        PhoneTransferDto dto = new PhoneTransferDto(
                1L,
                79123456789L,
                BigDecimal.valueOf(500.25),
                "Оплата услуг",
                321L
        );

        PhoneTransferEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
        assertEquals(dto.getPhoneNumber(), entity.getPhoneNumber());
        assertEquals(dto.getAmount(), entity.getAmount());
        assertEquals(dto.getPurpose(), entity.getPurpose());
        assertEquals(dto.getAccountDetailsId(), entity.getAccountDetailsId());
    }

    @Test
    void toDto_ShouldMapEntityToDto() {
        PhoneTransferEntity entity = new PhoneTransferEntity(
                3L,
                79098765432L,
                BigDecimal.valueOf(750.50),
                "Пополнение счета",
                654L
        );

        PhoneTransferDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getPhoneNumber(), dto.getPhoneNumber());
        assertEquals(entity.getAmount(), dto.getAmount());
        assertEquals(entity.getPurpose(), dto.getPurpose());
        assertEquals(entity.getAccountDetailsId(), dto.getAccountDetailsId());
    }

    @Test
    void mergeToEntity_ShouldMergeDtoToExistingEntityAndIgnoreId() {
        PhoneTransferDto dto = new PhoneTransferDto(
                888L,
                79111223344L,
                BigDecimal.valueOf(1200.00),
                "Обновленный телефонный перевод",
                777L
        );

        PhoneTransferEntity existingEntity = new PhoneTransferEntity(
                10L,
                79000112233L,
                BigDecimal.valueOf(500.00),
                "Старый телефонный перевод",
                222L
        );

        PhoneTransferEntity result = mapper.mergeToEntity(dto, existingEntity);

        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals(dto.getPhoneNumber(), result.getPhoneNumber());
        assertEquals(dto.getAmount(), result.getAmount());
        assertEquals(dto.getPurpose(), result.getPurpose());
        assertEquals(dto.getAccountDetailsId(), result.getAccountDetailsId());
    }

    @Test
    void toDtoList_ShouldMapEntityListToDtoList() {
        PhoneTransferEntity entity1 = new PhoneTransferEntity(
                1L,
                79123456789L,
                BigDecimal.valueOf(100.00),
                "Мобильная связь",
                101L
        );
        PhoneTransferEntity entity2 = new PhoneTransferEntity(
                2L,
                79098765432L,
                BigDecimal.valueOf(200.00),
                "Интернет",
                102L
        );
        PhoneTransferEntity entity3 = new PhoneTransferEntity(
                3L,
                79111223344L,
                BigDecimal.valueOf(300.00),
                "Такси",
                103L
        );

        List<PhoneTransferEntity> entities = Arrays.asList(entity1, entity2, entity3);

        List<PhoneTransferDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertEquals(3, dtos.size());

        assertEquals(entity1.getId(), dtos.get(0).getId());
        assertEquals(entity1.getPhoneNumber(), dtos.get(0).getPhoneNumber());
        assertEquals(entity1.getAmount(), dtos.get(0).getAmount());
        assertEquals(entity1.getPurpose(), dtos.get(0).getPurpose());

        assertEquals(entity2.getId(), dtos.get(1).getId());
        assertEquals(entity3.getId(), dtos.get(2).getId());
    }

    @Test
    void toDtoList_WithSingleEntity_ShouldReturnSingleDto() {
        PhoneTransferEntity entity = new PhoneTransferEntity(
                1L,
                79123456789L,
                BigDecimal.valueOf(100.00),
                "Тестовый перевод",
                101L
        );
        List<PhoneTransferEntity> entities = Arrays.asList(entity);

        List<PhoneTransferDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertEquals(1, dtos.size());
        assertEquals(entity.getId(), dtos.get(0).getId());
        assertEquals(entity.getPhoneNumber(), dtos.get(0).getPhoneNumber());
    }

    @Test
    void toDtoList_WithEmptyList_ShouldReturnEmptyList() {
        List<PhoneTransferEntity> entities = Arrays.asList();

        List<PhoneTransferDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }

    @Test
    void toDtoList_WithNullList_ShouldReturnNull() {
        List<PhoneTransferDto> dtos = mapper.toDtoList(null);

        assertNull(dtos);
    }

    @Test
    void toEntity_WithNullDto_ShouldReturnNull() {
        PhoneTransferEntity entity = mapper.toEntity(null);

        assertNull(entity);
    }

    @Test
    void toDto_WithNullEntity_ShouldReturnNull() {
        PhoneTransferDto dto = mapper.toDto(null);

        assertNull(dto);
    }

    @Test
    void mergeToEntity_WithNullDto_ShouldReturnTargetEntity() {
        PhoneTransferEntity existingEntity = new PhoneTransferEntity(
                1L,
                79123456789L,
                BigDecimal.valueOf(100.00),
                "Тестовый перевод",
                101L
        );

        PhoneTransferEntity result = mapper.mergeToEntity(null, existingEntity);

        assertNotNull(result);
        assertEquals(existingEntity.getId(), result.getId());
        assertEquals(existingEntity.getPhoneNumber(), result.getPhoneNumber());
        assertEquals(existingEntity.getAmount(), result.getAmount());
        assertEquals(existingEntity.getPurpose(), result.getPurpose());
    }
}