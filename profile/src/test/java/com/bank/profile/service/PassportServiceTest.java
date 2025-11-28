package com.bank.profile.service;

import com.bank.profile.dto.PassportDto;
import com.bank.profile.entity.PassportEntity;
import com.bank.profile.mapper.PassportMapper;
import com.bank.profile.repository.PassportRepository;
import com.bank.profile.service.impl.PassportServiceImp;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PassportServiceTest {

    @Mock
    private PassportRepository repository;

    @Mock
    private PassportMapper mapper;

    @InjectMocks
    private PassportServiceImp service;

    @Test
    void findById_shouldReturnPassport() {
        Long id = 1L;
        PassportEntity entity = new PassportEntity();
        PassportDto dto = new PassportDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        PassportDto result = service.findById(id);

        assertEquals(dto, result);
    }

    @Test
    void save_shouldSavePassport() {
        PassportDto inputDto = new PassportDto();
        PassportEntity entity = new PassportEntity();
        PassportDto outputDto = new PassportDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        PassportDto result = service.save(inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    void update_shouldUpdatePassport() {
        Long id = 1L;
        PassportDto inputDto = new PassportDto();
        PassportEntity existingEntity = new PassportEntity();
        PassportEntity updatedEntity = new PassportEntity();
        PassportDto outputDto = new PassportDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        PassportDto result = service.update(id, inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    void findAllById_shouldReturnPassports() {
        List<Long> ids = List.of(1L, 2L);
        List<PassportEntity> entities = List.of(new PassportEntity());
        List<PassportDto> dtos = List.of(new PassportDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<PassportDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }
}