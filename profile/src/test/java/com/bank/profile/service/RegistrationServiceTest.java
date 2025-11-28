package com.bank.profile.service;

import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.entity.RegistrationEntity;
import com.bank.profile.mapper.RegistrationMapper;
import com.bank.profile.repository.RegistrationRepository;
import com.bank.profile.service.impl.RegistrationServiceImp;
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
class RegistrationServiceTest {

    @Mock
    private RegistrationRepository repository;

    @Mock
    private RegistrationMapper mapper;

    @InjectMocks
    private RegistrationServiceImp service;

    @Test
    void findById_shouldReturnRegistration() {
        Long id = 1L;
        RegistrationEntity entity = new RegistrationEntity();
        RegistrationDto dto = new RegistrationDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        RegistrationDto result = service.findById(id);

        assertEquals(dto, result);
    }

    @Test
    void save_shouldSaveRegistration() {
        RegistrationDto inputDto = new RegistrationDto();
        RegistrationEntity entity = new RegistrationEntity();
        RegistrationDto outputDto = new RegistrationDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        RegistrationDto result = service.save(inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    void update_shouldUpdateRegistration() {
        Long id = 1L;
        RegistrationDto inputDto = new RegistrationDto();
        RegistrationEntity existingEntity = new RegistrationEntity();
        RegistrationEntity updatedEntity = new RegistrationEntity();
        RegistrationDto outputDto = new RegistrationDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        RegistrationDto result = service.update(id, inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    void findAllById_shouldReturnRegistrations() {
        List<Long> ids = List.of(1L, 2L);
        List<RegistrationEntity> entities = List.of(new RegistrationEntity());
        List<RegistrationDto> dtos = List.of(new RegistrationDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<RegistrationDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }
}