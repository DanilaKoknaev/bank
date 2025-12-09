package com.bank.publicinfo.mapper;

import com.bank.publicinfo.dto.BankDetailsDto;
import com.bank.publicinfo.entity.BankDetailsEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BankDetailsMapperTest {

    private final BankDetailsMapper mapper = Mappers.getMapper(BankDetailsMapper.class);

    @Test
    @DisplayName("Маппинг BankDetailsEntity в BankDetailsDto, успешно")
    void toDto_shouldMapEntityToDto() {
        BankDetailsEntity entity = new BankDetailsEntity();
        entity.setId(1L);

        BankDetailsDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
    }

    @Test
    @DisplayName("Маппинг BankDetailsEntity в BankDetailsDto, на входе null")
    void toDto_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    @DisplayName("Маппинг BankDetailsDto в BankDetailsEntity, успешно")
    void toEntity_shouldMapDtoToEntity() {
        BankDetailsDto dto = new BankDetailsDto();

        BankDetailsEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
    }

    @Test
    @DisplayName("Маппинг BankDetailsDto в BankDetailsEntity, на входе null")
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    @DisplayName("Маппинг списка BankDetailsEntity в список BankDetailsDto, успешно")
    void toDtoList_shouldMapEntityListToDtoList() {
        List<BankDetailsEntity> entities = List.of(new BankDetailsEntity());

        List<BankDetailsDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertEquals(entities.size(), dtos.size());
    }

    @Test
    @DisplayName("Маппинг списка BankDetailsEntity в список BankDetailsDto, на входе null")
    void toDtoList_shouldReturnEmptyList_whenEntityListIsNull() {
        List<BankDetailsDto> dtos = mapper.toDtoList(null);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }

    @Test
    @DisplayName("Маппинг списка BankDetailsEntity в список BankDetailsDto, на входе пустой список")
    void toDtoList_shouldReturnEmptyList_whenEntityListIsEmpty() {
        List<BankDetailsEntity> entities = List.of();

        List<BankDetailsDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }
}