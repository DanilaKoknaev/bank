package com.bank.profile.service;

import com.bank.profile.dto.AccountDto;
import com.bank.profile.dto.ProfileDto;
import com.bank.profile.entity.ProfileEntity;
import com.bank.profile.feign.AccountFeignClient; // Добавлен импорт Feign клиента
import com.bank.profile.mapper.ProfileMapper;
import com.bank.profile.repository.ProfileRepository;
import com.bank.profile.service.impl.ProfileServiceImp;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal; // Импорт для BigDecimal
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.DisplayName;

@ExtendWith(MockitoExtension.class)
class ProfileServiceTest {

    @Mock
    private ProfileRepository repository;

    @Mock
    private ProfileMapper mapper;

    @Mock
    private AccountFeignClient accountFeignClient;

    @InjectMocks
    private ProfileServiceImp service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void findById_shouldReturnProfile() {
        Long id = 1L;
        Long accountId = 101L;

        ProfileEntity entity = new ProfileEntity();
        entity.setId(id);
        entity.setAccountId(accountId);

        AccountDto accountDto = new AccountDto();
        accountDto.setId(accountId);
        accountDto.setAccountNumber("123456789");
        accountDto.setBalance(BigDecimal.valueOf(1000.00));

        ProfileDto dto = new ProfileDto();
        dto.setId(id);
        dto.setAccount(accountDto);

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);
        when(accountFeignClient.getAccountById(accountId)).thenReturn(accountDto);

        ProfileDto result = service.findById(id);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        assertNotNull(result.getAccount());
        assertEquals(accountDto.getId(), result.getAccount().getId());
        verify(repository, times(1)).findById(id);
        verify(mapper, times(1)).toDto(entity);
        verify(accountFeignClient, times(1)).getAccountById(accountId);
    }

    @Test
    @DisplayName("Поиск по несуществующему id, ошибка")
    void findById_shouldThrowEntityNotFoundException() {
        Long id = 1L;

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.findById(id));
        verify(accountFeignClient, never()).getAccountById(anyLong());
    }

    @Test
    @DisplayName("Сохранение Profile, успешно")
    void save_shouldSaveProfile() {
        ProfileDto inputDto = new ProfileDto();
        inputDto.setId(1L);

        ProfileEntity entity = new ProfileEntity();
        entity.setId(1L);

        ProfileDto outputDto = new ProfileDto();
        outputDto.setId(1L);

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        ProfileDto result = service.save(inputDto);

        assertEquals(outputDto, result);
        verify(repository, times(1)).save(entity);
    }


    @Test
    @DisplayName("Сохранение Profile, некорректный DTO, ошибка (если маппер бросает исключение)")
    void save_shouldThrowIllegalArgumentException_whenMapperToEntityIsInvalid() {
        ProfileDto inputDto = new ProfileDto();
        when(mapper.toEntity(inputDto)).thenThrow(new IllegalArgumentException("Invalid DTO"));

        assertThrows(IllegalArgumentException.class, () -> service.save(inputDto));
    }


    @Test
    @DisplayName("Обновление Profile, успешно")
    void update_shouldUpdateProfile() {
        Long id = 1L;
        Long accountId = 101L;

        AccountDto inputAccountDto = new AccountDto();
        inputAccountDto.setId(accountId);
        inputAccountDto.setAccountNumber("newAccNum");
        inputAccountDto.setBalance(BigDecimal.valueOf(2000.00));

        ProfileDto inputDto = new ProfileDto();
        inputDto.setPhoneNumber(1234567890L);
        inputDto.setEmail("test@example.com");
        inputDto.setNameOnCard("TEST TEST");
        inputDto.setInn(123456789012L);
        inputDto.setSnils(98765432101L);
        inputDto.setAccount(inputAccountDto);


        ProfileEntity existingEntity = new ProfileEntity();
        existingEntity.setId(id);
        existingEntity.setPhoneNumber(1111111111L);
        existingEntity.setEmail("old@example.com");
        existingEntity.setNameOnCard("OLD OLD");
        existingEntity.setInn(111111111111L);
        existingEntity.setSnils(22222222222L);
        existingEntity.setAccountId(99L);

        ProfileEntity updatedEntity = new ProfileEntity();
        updatedEntity.setId(id);
        updatedEntity.setPhoneNumber(inputDto.getPhoneNumber());
        updatedEntity.setEmail(inputDto.getEmail());
        updatedEntity.setNameOnCard(inputDto.getNameOnCard());
        updatedEntity.setInn(inputDto.getInn());
        updatedEntity.setSnils(inputDto.getSnils());
        updatedEntity.setAccountId(accountId);

        ProfileDto outputDto = new ProfileDto();
        outputDto.setId(id);
        outputDto.setPhoneNumber(inputDto.getPhoneNumber());
        outputDto.setEmail(inputDto.getEmail());
        outputDto.setNameOnCard(inputDto.getNameOnCard());
        outputDto.setInn(inputDto.getInn());
        outputDto.setSnils(inputDto.getSnils());
        outputDto.setAccount(inputAccountDto);

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(repository.save(any(ProfileEntity.class))).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        ProfileDto result = service.update(id, inputDto);

        assertNotNull(result);
        assertEquals(outputDto.getId(), result.getId());
        assertEquals(outputDto.getPhoneNumber(), result.getPhoneNumber());
        assertEquals(outputDto.getAccount().getId(), result.getAccount().getId());
        verify(repository, times(1)).findById(id);
        verify(repository, times(1)).save(any(ProfileEntity.class));
        verify(mapper, times(1)).toDto(updatedEntity);
    }


    @Test
    @DisplayName("Обновление Profile, по несуществующему id, ошибка")
    void update_shouldThrowEntityNotFoundException() {
        Long id = 1L;
        ProfileDto inputDto = new ProfileDto();
        inputDto.setAccount(new AccountDto(101L, null, null, null));


        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.update(id, inputDto));
        verify(repository, never()).save(any(ProfileEntity.class));
    }

    @Test
    @DisplayName("Поиск всех Profile по списку id, успешно")
    void findAllById_shouldReturnProfiles() {
        List<Long> ids = List.of(1L, 2L);
        Long accountId1 = 101L;
        Long accountId2 = 102L;

        ProfileEntity entity1 = new ProfileEntity();
        entity1.setId(1L);
        entity1.setAccountId(accountId1);

        ProfileEntity entity2 = new ProfileEntity();
        entity2.setId(2L);
        entity2.setAccountId(accountId2);

        List<ProfileEntity> entities = List.of(entity1, entity2);

        AccountDto accountDto1 = new AccountDto(accountId1, 1L, "acc1", BigDecimal.valueOf(100));
        AccountDto accountDto2 = new AccountDto(accountId2, 2L, "acc2", BigDecimal.valueOf(200));

        ProfileDto dto1 = new ProfileDto();
        dto1.setId(1L);
        dto1.setAccount(accountDto1);

        ProfileDto dto2 = new ProfileDto();
        dto2.setId(2L);
        dto2.setAccount(accountDto2);

        List<ProfileDto> dtos = List.of(dto1, dto2);


        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDto(entity1)).thenReturn(dto1);
        when(mapper.toDto(entity2)).thenReturn(dto2);

        List<ProfileDto> result = service.findAllById(ids);

        assertNotNull(result);
        assertEquals(dtos.size(), result.size());
        assertEquals(dtos.get(0).getId(), result.get(0).getId());
        assertEquals(dtos.get(0).getAccount().getId(), result.get(0).getAccount().getId());
        assertEquals(dtos.get(1).getId(), result.get(1).getId());
        assertEquals(dtos.get(1).getAccount().getId(), result.get(1).getAccount().getId());

        verify(repository, times(1)).findAllById(ids);
        verify(mapper, times(entities.size())).toDto(any(ProfileEntity.class));
        verify(accountFeignClient, never()).getAccountById(anyLong());
    }

    @Test
    @DisplayName("Поиск всех Profile по пустому списку id, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenIdsListIsEmpty() {
        List<Long> ids = Collections.emptyList();
        when(repository.findAllById(ids)).thenReturn(Collections.emptyList());

        List<ProfileDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
        verify(repository, times(1)).findAllById(ids);
        verify(mapper, never()).toDto(any(ProfileEntity.class));
    }

    @Test
    @DisplayName("Поиск всех Profile по списку id, некоторые не найдены (репозиторий возвращает пустой список), возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenEntitiesNotFound() {
        List<Long> ids = List.of(1L, 2L);
        when(repository.findAllById(ids)).thenReturn(Collections.emptyList());

        List<ProfileDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
        verify(repository, times(1)).findAllById(ids);
        verify(mapper, never()).toDto(any(ProfileEntity.class));
    }

    @Test
    @DisplayName("Удаление Profile, успешно")
    void delete_shouldDeleteProfile() {
        Long id = 1L;
        service.delete(id);
        verify(repository, times(1)).deleteById(id);
    }
}