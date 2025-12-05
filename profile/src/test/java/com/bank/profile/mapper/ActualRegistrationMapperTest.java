package com.bank.profile.mapper;

import com.bank.profile.dto.ActualRegistrationDto;
import com.bank.profile.entity.ActualRegistrationEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ActualRegistrationMapperTest {

    private final ActualRegistrationMapper mapper = Mappers.getMapper(ActualRegistrationMapper.class);

    @Test
    @DisplayName("Маппинг ActualRegistrationEntity в ActualRegistrationDto, успешно")
    void toDto_shouldMapEntityToDto() {
        ActualRegistrationEntity entity = new ActualRegistrationEntity();
        entity.setId(1L);
        entity.setCountry("Country1");
        entity.setRegion("Region1");
        entity.setCity("City1");
        entity.setDistrict("District1");
        entity.setLocality("Locality1");
        entity.setStreet("Street1");
        entity.setHouseNumber("1");
        entity.setHouseBlock("A");
        entity.setFlatNumber("1");
        entity.setIndex(123456L);

        ActualRegistrationDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals("Country1", dto.getCountry());
        assertEquals("Region1", dto.getRegion());
        assertEquals("City1", dto.getCity());
        assertEquals("District1", dto.getDistrict());
        assertEquals("Locality1", dto.getLocality());
        assertEquals("Street1", dto.getStreet());
        assertEquals("1", dto.getHouseNumber());
        assertEquals("A", dto.getHouseBlock());
        assertEquals("1", dto.getFlatNumber());
        assertEquals(123456L, dto.getIndex());
    }

    @Test
    @DisplayName("Маппинг ActualRegistrationEntity в ActualRegistrationDto, на входе null")
    void toDto_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    @DisplayName("Маппинг ActualRegistrationDto в ActualRegistrationEntity, успешно")
    void toEntity_shouldMapDtoToEntity() {
        ActualRegistrationDto dto = new ActualRegistrationDto();
        dto.setCountry("Country1");
        dto.setRegion("Region1");
        dto.setCity("City1");
        dto.setDistrict("District1");
        dto.setLocality("Locality1");
        dto.setStreet("Street1");
        dto.setHouseNumber("1");
        dto.setHouseBlock("A");
        dto.setFlatNumber("1");
        dto.setIndex(123456L);

        ActualRegistrationEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
        assertEquals(dto.getCountry(), entity.getCountry());
        assertEquals(dto.getRegion(), entity.getRegion());
        assertEquals(dto.getCity(), entity.getCity());
        assertEquals(dto.getDistrict(), entity.getDistrict());
        assertEquals(dto.getLocality(), entity.getLocality());
        assertEquals(dto.getStreet(), entity.getStreet());
        assertEquals(dto.getHouseNumber(), entity.getHouseNumber());
        assertEquals(dto.getHouseBlock(), entity.getHouseBlock());
        assertEquals(dto.getFlatNumber(), entity.getFlatNumber());
        assertEquals(dto.getIndex(), entity.getIndex());
    }

    @Test
    @DisplayName("Маппинг ActualRegistrationDto в ActualRegistrationEntity, на входе null")
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    @DisplayName("Маппинг списка ActualRegistrationEntity в список ActualRegistrationDto, успешно")
    void toDtoList_shouldMapEntitiesToDtos() {
        ActualRegistrationEntity entity1 = new ActualRegistrationEntity();
        entity1.setId(1L);
        entity1.setCountry("Country1");
        entity1.setCity("City1");

        ActualRegistrationEntity entity2 = new ActualRegistrationEntity();
        entity2.setId(2L);
        entity2.setCountry("Country2");
        entity2.setCity("City2");

        List<ActualRegistrationDto> dtos = mapper.toDtoList(List.of(entity1, entity2));

        assertNotNull(dtos);
        assertEquals(2, dtos.size());
        assertEquals(1L, dtos.get(0).getId());
        assertEquals("City1", dtos.get(0).getCity());
        assertEquals(2L, dtos.get(1).getId());
        assertEquals("City2", dtos.get(1).getCity());
    }

    @Test
    @DisplayName("Маппинг списка ActualRegistrationEntity в список ActualRegistrationDto, на входе пустой список")
    void toDtoList_shouldReturnEmptyList_whenEmptyList() {
        assertTrue(mapper.toDtoList(List.of()).isEmpty());
    }

    @Test
    @DisplayName("Объединение ActualRegistrationDto в существующий ActualRegistrationEntity, успешно")
    void mergeToEntity_shouldMergeDtoToEntity() {
        ActualRegistrationDto dto = new ActualRegistrationDto();
        dto.setCountry("Country2");
        dto.setRegion("Region1");
        dto.setCity("City2");
        dto.setStreet("Street2");
        dto.setHouseNumber("2");
        dto.setIndex(654321L);

        ActualRegistrationEntity entity = new ActualRegistrationEntity();
        entity.setId(1L);
        entity.setCountry("Country1");
        entity.setRegion("Region1");
        entity.setCity("City1");
        entity.setStreet("Street1");
        entity.setHouseNumber("1");
        entity.setIndex(123456L);

        ActualRegistrationEntity merged = mapper.mergeToEntity(dto, entity);

        assertNotNull(merged);
        assertEquals(entity.getId(), merged.getId());
        assertEquals("Country2", merged.getCountry());
        assertEquals("City2", merged.getCity());
        assertEquals("Street2", merged.getStreet());
        assertEquals("2", merged.getHouseNumber());
        assertEquals(654321L, merged.getIndex());
        assertEquals("Region1", merged.getRegion());
    }

    @Test
    @DisplayName("Объединение ActualRegistrationDto в существующий ActualRegistrationEntity, на входе null DTO")
    void mergeToEntity_shouldNotMergeWhenDtoIsNull() {
        ActualRegistrationEntity entity = new ActualRegistrationEntity();
        entity.setId(1L);
        entity.setCountry("Country1");

        ActualRegistrationEntity merged = mapper.mergeToEntity(null, entity);

        assertNotNull(merged);
        assertEquals(entity.getId(), merged.getId());
        assertEquals(entity.getCountry(), merged.getCountry());
    }
}
