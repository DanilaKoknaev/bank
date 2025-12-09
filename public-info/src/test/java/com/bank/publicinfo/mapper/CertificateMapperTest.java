package com.bank.publicinfo.mapper;

import com.bank.publicinfo.dto.CertificateDto;
import com.bank.publicinfo.entity.CertificateEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CertificateMapperTest {

    private final CertificateMapper mapper = Mappers.getMapper(CertificateMapper.class);

    @Test
    @DisplayName("Маппинг CertificateEntity в CertificateDto, успешно")
    void toDto_shouldMapEntityToDto() {
        CertificateEntity entity = new CertificateEntity();
        entity.setId(1L);

        CertificateDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
    }

    @Test
    @DisplayName("Маппинг CertificateEntity в CertificateDto, на входе null")
    void toDto_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    @DisplayName("Маппинг CertificateDto в CertificateEntity, успешно")
    void toEntity_shouldMapDtoToEntity() {
        CertificateDto dto = new CertificateDto();

        CertificateEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
    }

    @Test
    @DisplayName("Маппинг CertificateDto в CertificateEntity, на входе null")
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    @DisplayName("Маппинг списка CertificateEntity в список CertificateDto, успешно")
    void toDtoList_shouldMapEntityListToDtoList() {
        List<CertificateEntity> entities = List.of(new CertificateEntity());

        List<CertificateDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertEquals(entities.size(), dtos.size());
    }

    @Test
    @DisplayName("Маппинг списка CertificateEntity в список CertificateDto, на входе null")
    void toDtoList_shouldReturnEmptyList_whenEntityListIsNull() {
        List<CertificateDto> dtos = mapper.toDtoList(null);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }

    @Test
    @DisplayName("Маппинг списка CertificateEntity в список CertificateDto, на входе пустой список")
    void toDtoList_shouldReturnEmptyList_whenEntityListIsEmpty() {
        List<CertificateEntity> entities = List.of();

        List<CertificateDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }
}