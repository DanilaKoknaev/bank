package com.bank.profile.mapper;

import com.bank.profile.dto.PassportDto;
import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.entity.PassportEntity;
import com.bank.profile.entity.RegistrationEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PassportMapperTest {

    private final PassportMapper mapper = Mappers.getMapper(PassportMapper.class);

    @Test
    @DisplayName("Маппинг PassportEntity в PassportDto, успешно")
    void toDto_shouldMapEntityToDto() {
        PassportEntity entity = createPassportEntity(1L);

        PassportDto dto = mapper.toDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getSeries(), dto.getSeries());
        assertEquals(entity.getNumber(), dto.getNumber());
        assertEquals(entity.getLastName(), dto.getLastName());
        assertEquals(entity.getFirstName(), dto.getFirstName());
        assertEquals(entity.getMiddleName(), dto.getMiddleName());
        assertEquals(entity.getGender(), dto.getGender());
        assertEquals(entity.getBirthDate(), dto.getBirthDate());
        assertEquals(entity.getIssuedBy(), dto.getIssuedBy());
        assertNotNull(dto.getRegistration());
        assertEquals(1L, dto.getRegistration().getId());
    }

    @Test
    @DisplayName("Маппинг PassportEntity в PassportDto, на входе null")
    void toDto_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    @DisplayName("Маппинг PassportDto в PassportEntity, успешно")
    void toEntity_shouldMapDtoToEntity() {
        PassportDto dto = createPassportDto();

        PassportEntity entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertNull(entity.getId());
        assertEquals(dto.getSeries(), entity.getSeries());
        assertEquals(dto.getRegistration().getId(), entity.getRegistration().getId());
    }

    @Test
    @DisplayName("Маппинг PassportDto в PassportEntity, на входе null")
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        assertNull(mapper.toEntity(null));
    }

    @Test
    @DisplayName("Маппинг списка PassportEntity в список PassportDto, успешно")
    void toDtoList_shouldMapEntitiesToDtos() {
        PassportEntity e1 = createPassportEntity(1L);
        PassportEntity e2 = createPassportEntity(2L);

        List<PassportDto> dtos = mapper.toDtoList(List.of(e1, e2));

        assertNotNull(dtos);
        assertEquals(2, dtos.size());
        assertEquals(1L, dtos.get(0).getId());
        assertEquals(2L, dtos.get(1).getId());
    }

    @Test
    @DisplayName("Маппинг списка PassportEntity в список PassportDto, на входе пустой список")
    void toDtoList_shouldReturnEmptyList_whenInputIsEmpty() {
        assertTrue(mapper.toDtoList(Collections.emptyList()).isEmpty());
    }

    @Test
    @DisplayName("Объединение PassportDto в существующий PassportEntity, успешно")
    void mergeToEntity_shouldMergeFieldsCorrectly() {
        PassportEntity entity = createPassportEntity(1L);

        PassportDto dto = new PassportDto();
        dto.setLastName("Updated");
        dto.setRegistration(createRegistrationDto(2L));

        PassportEntity merged = mapper.mergeToEntity(dto, entity);

        assertNotNull(merged);
        assertEquals(1L, merged.getId());
        assertEquals("Updated", merged.getLastName());
        assertEquals(2L, merged.getRegistration().getId());
        assertEquals(entity.getFirstName(), merged.getFirstName());
    }

    @Test
    @DisplayName("Объединение PassportDto в существующий PassportEntity, на входе null DTO")
    void mergeToEntity_shouldNotMergeWhenDtoIsNull() {
        PassportEntity entity = createPassportEntity(1L);
        PassportEntity merged = mapper.mergeToEntity(null, entity);
        assertNotNull(merged);
        assertEquals(entity.getId(), merged.getId());
        assertEquals(entity.getLastName(), merged.getLastName());
        assertEquals(entity.getFirstName(), merged.getFirstName());
    }

    private RegistrationEntity createRegistrationEntity(Long id) {
        RegistrationEntity entity = new RegistrationEntity();
        entity.setId(id);
        entity.setCountry("Country1");
        return entity;
    }

    private RegistrationDto createRegistrationDto(Long id) {
        RegistrationDto dto = new RegistrationDto();
        dto.setId(id);
        return dto;
    }

    private PassportEntity createPassportEntity(Long id) {
        PassportEntity entity = new PassportEntity();
        entity.setId(id);
        entity.setSeries(1234);
        entity.setNumber(123456L);
        entity.setLastName("LastName1");
        entity.setFirstName("FirstName1");
        entity.setMiddleName("MiddleName1");
        entity.setGender("MALE");
        entity.setBirthDate(LocalDate.of(1990, 1, 1));
        entity.setBirthPlace("BirthPlace1");
        entity.setIssuedBy("Issuer1");
        entity.setDateOfIssue(LocalDate.of(2010, 1, 1));
        entity.setDivisionCode(123456);
        entity.setExpirationDate(LocalDate.of(2030, 1, 1));
        entity.setRegistration(createRegistrationEntity(1L));
        return entity;
    }

    private PassportDto createPassportDto() {
        PassportDto dto = new PassportDto();
        dto.setSeries(1234);
        dto.setNumber(123456L);
        dto.setLastName("LastName1");
        dto.setFirstName("FirstName1");
        dto.setMiddleName("MiddleName1");
        dto.setGender("MALE");
        dto.setBirthDate(LocalDate.of(1990, 1, 1));
        dto.setBirthPlace("BirthPlace1");
        dto.setIssuedBy("Issuer1");
        dto.setDateOfIssue(LocalDate.of(2010, 1, 1));
        dto.setDivisionCode(123456);
        dto.setExpirationDate(LocalDate.of(2030, 1, 1));
        dto.setRegistration(createRegistrationDto(1L));
        return dto;
    }
}
