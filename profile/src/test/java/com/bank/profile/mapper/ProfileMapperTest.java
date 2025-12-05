package com.bank.profile.mapper;

import com.bank.profile.dto.ProfileDto;
import com.bank.profile.entity.ProfileEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProfileMapperTest {

    private final ProfileMapper mapper = Mappers.getMapper(ProfileMapper.class);

    @Test
    @DisplayName("Маппинг ProfileEntity в ProfileDto, успешно")
    void toDto_shouldMapEntityToDto() {
        ProfileEntity entity = new ProfileEntity();
        entity.setId(1L);
        entity.setPhoneNumber(1234567890L);

        ProfileDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getPhoneNumber(), dto.getPhoneNumber());
    }

    @Test
    @DisplayName("Маппинг ProfileEntity в ProfileDto, на входе null")
    void toDto_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    @DisplayName("Маппинг ProfileDto в ProfileEntity, успешно")
    void toEntity_shouldMapDtoToEntity() {
        ProfileDto dto = new ProfileDto();
        dto.setPhoneNumber(1234567890L);

        ProfileEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
        assertEquals(dto.getPhoneNumber(), entity.getPhoneNumber());
    }

    @Test
    @DisplayName("Маппинг ProfileDto в ProfileEntity, на входе null")
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    @DisplayName("Маппинг списка ProfileEntity в список ProfileDto, успешно")
    void toDtoList_shouldMapEntitiesToDtos() {
        ProfileEntity entity1 = new ProfileEntity();
        entity1.setId(1L);
        ProfileEntity entity2 = new ProfileEntity();
        entity2.setId(2L);

        List<ProfileDto> dtos = mapper.toDtoList(List.of(entity1, entity2));

        assertNotNull(dtos);
        assertEquals(2, dtos.size());
        assertEquals(1L, dtos.get(0).getId());
        assertEquals(2L, dtos.get(1).getId());
    }

    @Test
    @DisplayName("Маппинг списка ProfileEntity в список ProfileDto, на входе пустой список")
    void toDtoList_shouldReturnEmptyList_whenEmptyList() {
        assertTrue(mapper.toDtoList(List.of()).isEmpty());
    }

    @Test
    @DisplayName("Объединение ProfileDto в существующий ProfileEntity, успешно")
    void mergeToEntity_shouldMergeDtoToEntity() {
        ProfileDto dto = new ProfileDto();
        dto.setPhoneNumber(9876543210L);
        dto.setEmail("test@example.com");

        ProfileEntity entity = new ProfileEntity();
        entity.setId(1L);
        entity.setPhoneNumber(1234567890L);

        ProfileEntity merged = mapper.mergeToEntity(dto, entity);

        assertNotNull(merged);
        assertEquals(entity.getId(), merged.getId());
        assertEquals(dto.getPhoneNumber(), merged.getPhoneNumber());
        assertEquals(dto.getEmail(), merged.getEmail());
    }

    @Test
    @DisplayName("Объединение ProfileDto в существующий ProfileEntity, на входе null DTO")
    void mergeToEntity_shouldNotMergeWhenDtoIsNull() {
        ProfileEntity entity = new ProfileEntity();
        entity.setId(1L);
        entity.setPhoneNumber(1234567890L);

        ProfileEntity merged = mapper.mergeToEntity(null, entity);

        assertNotNull(merged);
        assertEquals(entity.getId(), merged.getId());
        assertEquals(entity.getPhoneNumber(), merged.getPhoneNumber());
    }
}
