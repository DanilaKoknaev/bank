package com.bank.profile.service;

import com.bank.profile.dto.AccountDetailsIdDto;
import com.bank.profile.entity.AccountDetailsIdEntity;
import com.bank.profile.mapper.AccountDetailsIdMapper;
import com.bank.profile.repository.AccountDetailsIdRepository;
import com.bank.profile.service.impl.AccountDetailsIdServiceImp;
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
class AccountDetailsIdServiceTest {

    @Mock
    private AccountDetailsIdRepository repository;

    @Mock
    private AccountDetailsIdMapper mapper;

    @InjectMocks
    private AccountDetailsIdServiceImp service;

    @Test
    void findById_shouldReturnAccountDetailsId() {
        Long id = 1L;
        AccountDetailsIdEntity entity = new AccountDetailsIdEntity();
        AccountDetailsIdDto dto = new AccountDetailsIdDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        AccountDetailsIdDto result = service.findById(id);

        assertEquals(dto, result);
    }

    @Test
    void save_shouldSaveAccountDetailsId() {
        AccountDetailsIdDto inputDto = new AccountDetailsIdDto();
        AccountDetailsIdEntity entity = new AccountDetailsIdEntity();
        AccountDetailsIdDto outputDto = new AccountDetailsIdDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        AccountDetailsIdDto result = service.save(inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    void update_shouldUpdateAccountDetailsId() {
        Long id = 1L;
        AccountDetailsIdDto inputDto = new AccountDetailsIdDto();
        AccountDetailsIdEntity existingEntity = new AccountDetailsIdEntity();
        AccountDetailsIdEntity updatedEntity = new AccountDetailsIdEntity();
        AccountDetailsIdDto outputDto = new AccountDetailsIdDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        AccountDetailsIdDto result = service.update(id, inputDto);
        assertEquals(outputDto, result);
    }

    @Test
    void findAllById_shouldReturnAccountDetailsIds() {
        List<Long> ids = List.of(1L, 2L);
        List<AccountDetailsIdEntity> entities = List.of(new AccountDetailsIdEntity());
        List<AccountDetailsIdDto> dtos = List.of(new AccountDetailsIdDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<AccountDetailsIdDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }
}