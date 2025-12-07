package com.bank.publicinfo.mapper;

import com.bank.publicinfo.dto.LicenseDto;
import com.bank.publicinfo.entity.LicenseEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LicenseMapperTest {

    private final LicenseMapper mapper = Mappers.getMapper(LicenseMapper.class);

    @Test
    @DisplayName("Маппинг LicenseEntity в LicenseDto, успешно")
    void toDto_shouldMapEntityToDto() {
        LicenseEntity entity = new LicenseEntity();
        entity.setId(1L);

        LicenseDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
    }

    @Test
    @DisplayName("Маппинг LicenseEntity в LicenseDto, на входе null")
    void toDto_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    @DisplayName("Маппинг LicenseDto в LicenseEntity, успешно")
    void toEntity_shouldMapDtoToEntity() {
        LicenseDto dto = new LicenseDto();

        LicenseEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
    }

    @Test
    @DisplayName("Маппинг LicenseDto в LicenseEntity, на входе null")
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    @DisplayName("Маппинг списка LicenseEntity в список LicenseDto, успешно")
    void toDtoList_shouldMapEntityListToDtoList() {
        List<LicenseEntity> entities = List.of(new LicenseEntity());

        List<LicenseDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertEquals(entities.size(), dtos.size());
    }

    @Test
    @DisplayName("Маппинг списка LicenseEntity в список LicenseDto, на входе null")
    void toDtoList_shouldReturnEmptyList_whenEntityListIsNull() {
        List<LicenseDto> dtos = mapper.toDtoList(null);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }

    @Test
    @DisplayName("Маппинг списка LicenseEntity в список LicenseDto, на входе пустой список")
    void toDtoList_shouldReturnEmptyList_whenEntityListIsEmpty() {
        List<LicenseEntity> entities = List.of();

        List<LicenseDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }
}