package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.BranchDto;
import com.bank.publicinfo.entity.BranchEntity;
import com.bank.publicinfo.mapper.BranchMapper;
import com.bank.publicinfo.repository.BranchRepository;
import com.bank.publicinfo.service.impl.BranchServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BranchServiceTest {

    @Mock
    private BranchRepository repository;

    @Mock
    private BranchMapper mapper;

    @InjectMocks
    private BranchServiceImpl service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void findById_shouldReturnBranch() {
        Long id = 1L;
        BranchEntity entity = new BranchEntity();
        BranchDto dto = new BranchDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        BranchDto result = service.findById(id);

        assertEquals(dto, result);
    }

    @Test
    @DisplayName("Поиск по несуществующему id, ошибка")
    void findById_shouldThrowEntityNotFoundException() {
        Long id = 1L;

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.findById(id));
    }

    @Test
    @DisplayName("Сохранение Branch, успешно")
    void create_shouldCreateBranch() {
        BranchDto inputDto = new BranchDto();
        BranchEntity entity = new BranchEntity();
        BranchDto outputDto = new BranchDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        BranchDto result = service.create(inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("Сохранение Branch, некорректный DTO, ошибка")
    void create_shouldThrowIllegalArgumentException_whenInputDtoIsInvalid() {
        BranchDto inputDto = new BranchDto();

        when(mapper.toEntity(inputDto)).thenThrow(new IllegalArgumentException());

        assertThrows(IllegalArgumentException.class, () -> service.create(inputDto));
    }

    @Test
    @DisplayName("Обновление Branch, успешно")
    void update_shouldUpdateBranch() {
        Long id = 1L;
        BranchDto inputDto = new BranchDto();
        BranchEntity existingEntity = new BranchEntity();
        BranchEntity updatedEntity = new BranchEntity();
        BranchDto outputDto = new BranchDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        BranchDto result = service.update(id, inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(updatedEntity);
    }

    @Test
    @DisplayName("Обновление Branch, по несуществующему id, ошибка")
    void update_shouldThrowEntityNotFoundException() {
        Long id = 1L;
        BranchDto inputDto = new BranchDto();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.update(id, inputDto));
    }

    @Test
    @DisplayName("Поиск всех Branch по списку id, успешно")
    void findAllById_shouldReturnBranches() {
        List<Long> ids = List.of(1L, 2L);
        List<BranchEntity> entities = List.of(new BranchEntity());
        List<BranchDto> dtos = List.of(new BranchDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<BranchDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }

    @Test
    @DisplayName("Поиск всех Branch по пустому списку id, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenIdsListIsEmpty() {
        List<Long> ids = List.of();

        when(repository.findAllById(ids)).thenReturn(List.of());

        List<BranchDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Поиск всех Branch по списку id, некоторые не найдены, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenEntitiesNotFound() {
        List<Long> ids = List.of(1L, 2L);

        when(repository.findAllById(ids)).thenReturn(List.of());

        List<BranchDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

}

