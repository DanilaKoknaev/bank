package com.bank.transfer.mapper;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.entity.AuditEntity;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.sql.Timestamp;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;


class AuditMapperTest {

    private final AuditMapper mapper = Mappers.getMapper(AuditMapper.class);

    @Test
    void toDto_ShouldMapEntityToDto() {
        Timestamp createdAt = Timestamp.valueOf(LocalDateTime.now().minusHours(1));
        Timestamp modifiedAt = Timestamp.valueOf(LocalDateTime.now());

        AuditEntity entity = new AuditEntity(
                1L,
                "AccountTransfer",
                "CREATE",
                "user123",
                "user123",
                createdAt,
                modifiedAt,
                "{\"amount\":1000}",
                "{\"amount\":1000,\"purpose\":\"Payment\"}"
        );

        AuditDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getEntityType(), dto.getEntityType());
        assertEquals(entity.getOperationType(), dto.getOperationType());
        assertEquals(entity.getCreatedBy(), dto.getCreatedBy());
        assertEquals(entity.getModifiedBy(), dto.getModifiedBy());
        assertEquals(entity.getCreatedAt(), dto.getCreatedAt());
        assertEquals(entity.getModifiedAt(), dto.getModifiedAt());
        assertEquals(entity.getNewEntityJson(), dto.getNewEntityJson());
        assertEquals(entity.getEntityJson(), dto.getEntityJson());
    }

    @Test
    void toDto_WithNullEntity_ShouldReturnNull() {
        AuditDto dto = mapper.toDto(null);

        assertNull(dto);
    }

    @Test
    void toDto_WithPartialData_ShouldMapCorrectly() {
        AuditEntity entity = new AuditEntity();
        entity.setId(1L);
        entity.setEntityType("CardTransfer");
        entity.setOperationType("UPDATE");
        entity.setCreatedBy("admin");

        AuditDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals("CardTransfer", dto.getEntityType());
        assertEquals("UPDATE", dto.getOperationType());
        assertEquals("admin", dto.getCreatedBy());
        assertNull(dto.getModifiedBy());
        assertNull(dto.getCreatedAt());
        assertNull(dto.getModifiedAt());
        assertNull(dto.getNewEntityJson());
        assertNull(dto.getEntityJson());
    }
}