package com.bank.profile.mapper;

import com.bank.profile.dto.AccountDetailsIdDto;
import com.bank.profile.dto.ProfileDto;
import com.bank.profile.entity.AccountDetailsIdEntity;
import com.bank.profile.entity.ProfileEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AccountDetailsIdMapperTest {

    private final AccountDetailsIdMapper mapper = Mappers.getMapper(AccountDetailsIdMapper.class);

    @Test
    @DisplayName("Маппинг AccountDetailsIdEntity в AccountDetailsIdDto, успешно")
    void toDto_shouldMapEntityToDto() {
        ProfileEntity profileEntity = new ProfileEntity();
        profileEntity.setId(1L);

        AccountDetailsIdEntity entity = new AccountDetailsIdEntity();
        entity.setId(1L);
        entity.setAccountId(12345L);
        entity.setProfile(profileEntity);

        AccountDetailsIdDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getAccountId(), dto.getAccountId());
        assertNotNull(dto.getProfile());
        assertEquals(entity.getProfile().getId(), dto.getProfile().getId());
    }

    @Test
    @DisplayName("Маппинг AccountDetailsIdEntity в AccountDetailsIdDto, на входе null")
    void toDto_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    @DisplayName("Маппинг AccountDetailsIdDto в AccountDetailsIdEntity, успешно")
    void toEntity_shouldMapDtoToEntity() {
        ProfileDto profileDto = new ProfileDto();
        profileDto.setId(1L);

        AccountDetailsIdDto dto = new AccountDetailsIdDto();
        dto.setAccountId(12345L);
        dto.setProfile(profileDto);

        AccountDetailsIdEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
        assertEquals(dto.getAccountId(), entity.getAccountId());
        assertNotNull(entity.getProfile());
        assertEquals(dto.getProfile().getId(), entity.getProfile().getId());
    }

    @Test
    @DisplayName("Маппинг AccountDetailsIdDto в AccountDetailsIdEntity, на входе null")
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    @DisplayName("Маппинг списка AccountDetailsIdEntity в список AccountDetailsIdDto, успешно")
    void toDtoList_shouldMapEntitiesToDtos() {
        ProfileEntity profileEntity = new ProfileEntity();
        profileEntity.setId(1L);

        AccountDetailsIdEntity entity1 = new AccountDetailsIdEntity();
        entity1.setId(1L);
        entity1.setAccountId(111L);
        entity1.setProfile(profileEntity);

        AccountDetailsIdEntity entity2 = new AccountDetailsIdEntity();
        entity2.setId(2L);
        entity2.setAccountId(222L);
        entity2.setProfile(profileEntity);

        List<AccountDetailsIdDto> dtos = mapper.toDtoList(List.of(entity1, entity2));

        assertNotNull(dtos);
        assertEquals(2, dtos.size());
        assertEquals(1L, dtos.get(0).getId());
        assertEquals(111L, dtos.get(0).getAccountId());
        assertEquals(2L, dtos.get(1).getId());
        assertEquals(222L, dtos.get(1).getAccountId());
    }

    @Test
    @DisplayName("Маппинг списка AccountDetailsIdEntity в список AccountDetailsIdDto, на входе пустой список")
    void toDtoList_shouldReturnEmptyList_whenEmptyList() {
        assertTrue(mapper.toDtoList(List.of()).isEmpty());
    }

    @Test
    @DisplayName("Объединение AccountDetailsIdDto в существующий AccountDetailsIdEntity, успешно")
    void mergeToEntity_shouldMergeDtoToEntity() {
        ProfileDto profileDto = new ProfileDto();
        profileDto.setId(2L);

        AccountDetailsIdDto dto = new AccountDetailsIdDto();
        dto.setAccountId(99999L);
        dto.setProfile(profileDto);

        ProfileEntity existingProfile = new ProfileEntity();
        existingProfile.setId(1L);

        AccountDetailsIdEntity entity = new AccountDetailsIdEntity();
        entity.setId(1L);
        entity.setAccountId(12345L);
        entity.setProfile(existingProfile);

        AccountDetailsIdEntity merged = mapper.mergeToEntity(dto, entity);

        assertNotNull(merged);
        assertEquals(entity.getId(), merged.getId());
        assertEquals(dto.getAccountId(), merged.getAccountId());
        assertNotNull(merged.getProfile());
        assertEquals(dto.getProfile().getId(), merged.getProfile().getId());
    }

    @Test
    @DisplayName("Объединение AccountDetailsIdDto в существующий AccountDetailsIdEntity, на входе null DTO")
    void mergeToEntity_shouldNotMergeWhenDtoIsNull() {
        ProfileEntity existingProfile = new ProfileEntity();
        existingProfile.setId(1L);
        AccountDetailsIdEntity entity = new AccountDetailsIdEntity();
        entity.setId(1L);
        entity.setAccountId(12345L);
        entity.setProfile(existingProfile);

        AccountDetailsIdEntity merged = mapper.mergeToEntity(null, entity);

        assertNotNull(merged);
        assertEquals(entity.getId(), merged.getId());
        assertEquals(entity.getAccountId(), merged.getAccountId());
        assertEquals(entity.getProfile().getId(), merged.getProfile().getId());
    }
}
