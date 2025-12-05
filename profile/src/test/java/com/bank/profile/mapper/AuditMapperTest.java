package com.bank.profile.mapper;

import com.bank.profile.dto.AuditDto;
import com.bank.profile.entity.AuditEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mapstruct.factory.Mappers;

import java.sql.Timestamp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class AuditMapperTest {

    private final AuditMapper mapper = Mappers.getMapper(AuditMapper.class);

    @Test
    @DisplayName("Маппинг AuditEntity в AuditDto, успешно")
    void toDto_shouldMapEntityToDto() {
        AuditEntity entity = new AuditEntity();
        entity.setId(1L);
        entity.setEntityType("Profile");
        entity.setOperationType("CREATE");
        entity.setCreatedBy("user123");
        entity.setModifiedBy("admin");
        entity.setCreatedAt(Timestamp.valueOf("2023-01-01 10:00:00"));
        entity.setModifiedAt(Timestamp.valueOf("2023-01-01 11:00:00"));
        entity.setNewEntityJson("{\"name\":\"John\"}");
        entity.setEntityJson("{\"name\":\"Jane\"}");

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
    @DisplayName("Маппинг AuditEntity в AuditDto, на входе null")
    void toDto_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }
}
