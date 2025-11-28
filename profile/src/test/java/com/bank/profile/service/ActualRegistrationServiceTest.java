package com.bank.profile.service;

import com.bank.profile.dto.ActualRegistrationDto;
import com.bank.profile.entity.ActualRegistrationEntity;
import com.bank.profile.mapper.ActualRegistrationMapper;
import com.bank.profile.repository.ActualRegistrationRepository;
import com.bank.profile.service.impl.ActualRegistrationServiceImp;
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
class ActualRegistrationServiceTest {

    @Mock
    private ActualRegistrationRepository repository;

    @Mock
    private ActualRegistrationMapper mapper;

    @InjectMocks
    private ActualRegistrationServiceImp service;

    @Test
    void findById_shouldReturnActualRegistration() {
        Long id = 1L;
        ActualRegistrationEntity entity = new ActualRegistrationEntity();
        ActualRegistrationDto dto = new ActualRegistrationDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        ActualRegistrationDto result = service.findById(id);

        assertEquals(dto, result);
    }

    @Test
    void save_shouldSaveActualRegistration() {
        ActualRegistrationDto inputDto = new ActualRegistrationDto();
        ActualRegistrationEntity entity = new ActualRegistrationEntity();
        ActualRegistrationDto outputDto = new ActualRegistrationDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        ActualRegistrationDto result = service.save(inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    void update_shouldUpdateActualRegistration() {
        Long id = 1L;
        ActualRegistrationDto inputDto = new ActualRegistrationDto();
        ActualRegistrationEntity existingEntity = new ActualRegistrationEntity();
        ActualRegistrationEntity updatedEntity = new ActualRegistrationEntity();
        ActualRegistrationDto outputDto = new ActualRegistrationDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        ActualRegistrationDto result = service.update(id, inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    void findAllById_shouldReturnActualRegistrations() {
        List<Long> ids = List.of(1L, 2L);
        List<ActualRegistrationEntity> entities = List.of(new ActualRegistrationEntity());
        List<ActualRegistrationDto> dtos = List.of(new ActualRegistrationDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<ActualRegistrationDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }
}