package com.bank.publicinfo.mapper;

import com.bank.publicinfo.dto.AtmDto;
import com.bank.publicinfo.dto.BranchDto;
import com.bank.publicinfo.entity.AtmEntity;
import com.bank.publicinfo.entity.BranchEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AtmMapperTest {

    private final AtmMapper mapper = Mappers.getMapper(AtmMapper.class);

    @Test
    @DisplayName("Маппинг AtmEntity в AtmDto, успешно")
    void toDto_shouldMapEntityToDto() {
        BranchEntity branchEntity = new BranchEntity();
        branchEntity.setId(1L);

        AtmEntity entity = new AtmEntity();
        entity.setId(1L);
        entity.setAddress("Toronto");
        entity.setStartOfWork(LocalTime.of(9, 0, 0));
        entity.setEndOfWork(LocalTime.of(19, 0, 0));
        entity.setAllHours(false);
        entity.setBranch(branchEntity);

        AtmDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getAddress(), dto.getAddress());
        assertEquals(entity.getStartOfWork(), dto.getStartOfWork());
        assertEquals(entity.getEndOfWork(), dto.getEndOfWork());
        assertEquals(entity.getAllHours(), dto.getAllHours());
        assertNotNull(dto.getBranch());
        assertEquals(entity.getBranch().getId(), dto.getBranch().getId());
    }

    @Test
    @DisplayName("Маппинг AtmEntity в AtmDto, на входе null")
    void toDto_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    @DisplayName("Маппинг AtmDto в AtmEntity, успешно")
    void toEntity_shouldMapDtoToEntity() {
        BranchDto branchDto = new BranchDto();
        branchDto.setId(1L);

        AtmDto dto = new AtmDto();
        dto.setAddress("Toronto");
        dto.setStartOfWork(LocalTime.of(9, 0, 0));
        dto.setEndOfWork(LocalTime.of(19, 0, 0));
        dto.setAllHours(false);
        dto.setBranch(branchDto);

        AtmEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
        assertEquals(dto.getAddress(), entity.getAddress());
        assertEquals(dto.getStartOfWork(), entity.getStartOfWork());
        assertEquals(dto.getEndOfWork(), entity.getEndOfWork());
        assertEquals(dto.getAllHours(), entity.getAllHours());
        assertNotNull(entity.getBranch());
        assertEquals(dto.getBranch().getId(), entity.getBranch().getId());
    }

    @Test
    @DisplayName("Маппинг AtmDto в AtmEntity, на входе null")
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    @DisplayName("Маппинг списка AtmEntity в список AtmDto, успешно")
    void toDtoList_shouldMapEntitiesToDtos() {
        BranchEntity branchEntity = new BranchEntity();
        branchEntity.setId(1L);

        AtmEntity entity1 = new AtmEntity();
        entity1.setId(1L);
        entity1.setAddress("Toronto");
        entity1.setBranch(branchEntity);

        AtmEntity entity2 = new AtmEntity();
        entity2.setId(2L);
        entity2.setAddress("Moscow");
        entity2.setBranch(branchEntity);

        List<AtmDto> dtos = mapper.toDtoList(List.of(entity1, entity2));

        assertNotNull(dtos);
        assertEquals(2, dtos.size());
        assertEquals(1L, dtos.get(0).getId());
        assertEquals(2L, dtos.get(1).getId());
    }

    @Test
    @DisplayName("Маппинг списка AtmEntity в список AtmDto, на входе пустой список")
    void toDtoList_shouldReturnEmptyList_whenEmptyList() {
        assertTrue(mapper.toDtoList(List.of()).isEmpty());
    }

    @Test
    @DisplayName("Объединение AtmDto в существующий AtmEntity, успешно")
    void mergeToEntity_shouldMergeDtoToEntity() {
        BranchDto branchDto = new BranchDto();
        branchDto.setId(2L);

        AtmDto dto = new AtmDto();
        dto.setAddress("Updated Address");
        dto.setStartOfWork(LocalTime.of(8, 0, 0));
        dto.setEndOfWork(LocalTime.of(22, 0, 0));
        dto.setAllHours(true);
        dto.setBranch(branchDto);

        BranchEntity existingBranch = new BranchEntity();
        existingBranch.setId(1L);

        AtmEntity entity = new AtmEntity();
        entity.setId(1L);
        entity.setAddress("Old Address");
        entity.setBranch(existingBranch);

        AtmEntity merged = mapper.mergeToEntity(dto, entity);

        assertNotNull(merged);
        assertEquals(entity.getId(), merged.getId());
        assertEquals(dto.getAddress(), merged.getAddress());
        assertEquals(dto.getStartOfWork(), merged.getStartOfWork());
        assertEquals(dto.getEndOfWork(), merged.getEndOfWork());
        assertEquals(dto.getAllHours(), merged.getAllHours());
        assertNotNull(merged.getBranch());
        assertEquals(dto.getBranch().getId(), merged.getBranch().getId());
    }

    @Test
    @DisplayName("Объединение AtmDto в существующий AtmEntity, на входе null DTO")
    void mergeToEntity_shouldNotMergeWhenDtoIsNull() {
        BranchEntity existingBranch = new BranchEntity();
        existingBranch.setId(1L);

        AtmEntity entity = new AtmEntity();
        entity.setId(1L);
        entity.setAddress("Old Address");
        entity.setBranch(existingBranch);

        AtmEntity merged = mapper.mergeToEntity(null, entity);

        assertNotNull(merged);
        assertEquals(entity.getId(), merged.getId());
        assertEquals(entity.getAddress(), merged.getAddress());
        assertEquals(entity.getBranch().getId(), merged.getBranch().getId());
    }

}