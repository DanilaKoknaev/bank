package com.bank.publicinfo.mapper;

import com.bank.publicinfo.dto.BranchDto;
import com.bank.publicinfo.entity.BranchEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BranchMapperTest {

    private final BranchMapper mapper = Mappers.getMapper(BranchMapper.class);

    @Test
    @DisplayName("Маппинг BranchEntity в BranchDto, успешно")
    void toDto_shouldMapEntityToDto() {
        BranchEntity entity = new BranchEntity();
        entity.setId(1L);

        BranchDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
    }

    @Test
    @DisplayName("Маппинг BranchEntity в BranchDto, на входе null")
    void toDto_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    @DisplayName("Маппинг BranchDto в BranchEntity, успешно")
    void toEntity_shouldMapDtoToEntity() {
        BranchDto dto = new BranchDto();

        BranchEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
    }

    @Test
    @DisplayName("Маппинг BranchDto в BranchEntity, на входе null")
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    @DisplayName("Маппинг списка BranchEntity в список BranchDto, успешно")
    void toDtoList_shouldMapEntityListToDtoList() {
        List<BranchEntity> entities = List.of(new BranchEntity());

        List<BranchDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertEquals(entities.size(), dtos.size());
    }

    @Test
    @DisplayName("Маппинг списка BranchEntity в список BranchDto, на входе null")
    void toDtoList_shouldReturnEmptyList_whenEntityListIsNull() {
        List<BranchDto> dtos = mapper.toDtoList(null);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }

    @Test
    @DisplayName("Маппинг списка BranchEntity в список BranchDto, на входе пустой список")
    void toDtoList_shouldReturnEmptyList_whenEntityListIsEmpty() {
        List<BranchEntity> entities = List.of();

        List<BranchDto> dtos = mapper.toDtoList(entities);

        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }

}

