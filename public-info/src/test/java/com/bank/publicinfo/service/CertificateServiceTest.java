package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.CertificateDto;
import com.bank.publicinfo.entity.CertificateEntity;
import com.bank.publicinfo.mapper.CertificateMapper;
import com.bank.publicinfo.repository.CertificateRepository;
import com.bank.publicinfo.service.impl.CertificateServiceImpl;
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
class CertificateServiceTest {

    @Mock
    private CertificateRepository repository;

    @Mock
    private CertificateMapper mapper;

    @InjectMocks
    private CertificateServiceImpl service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void findById_shouldReturnCertificate() {
        Long id = 1L;
        CertificateEntity entity = new CertificateEntity();
        CertificateDto dto = new CertificateDto();

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        CertificateDto result = service.findById(id);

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
    @DisplayName("Сохранение Certificate, успешно")
    void create_shouldCreateCertificate() {
        CertificateDto inputDto = new CertificateDto();
        CertificateEntity entity = new CertificateEntity();
        CertificateDto outputDto = new CertificateDto();

        when(mapper.toEntity(inputDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(outputDto);

        CertificateDto result = service.create(inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("Сохранение Certificate, некорректный DTO, ошибка")
    void create_shouldThrowIllegalArgumentException_whenInputDtoIsInvalid() {
        CertificateDto inputDto = new CertificateDto();

        when(mapper.toEntity(inputDto)).thenThrow(new IllegalArgumentException());

        assertThrows(IllegalArgumentException.class, () -> service.create(inputDto));
    }

    @Test
    @DisplayName("Обновление Certificate, успешно")
    void update_shouldUpdateCertificate() {
        Long id = 1L;
        CertificateDto inputDto = new CertificateDto();
        CertificateEntity existingEntity = new CertificateEntity();
        CertificateEntity updatedEntity = new CertificateEntity();
        CertificateDto outputDto = new CertificateDto();

        when(repository.findById(id)).thenReturn(Optional.of(existingEntity));
        when(mapper.mergeToEntity(inputDto, existingEntity)).thenReturn(updatedEntity);
        when(repository.save(updatedEntity)).thenReturn(updatedEntity);
        when(mapper.toDto(updatedEntity)).thenReturn(outputDto);

        CertificateDto result = service.update(id, inputDto);

        assertEquals(outputDto, result);
        verify(repository).save(updatedEntity);
    }

    @Test
    @DisplayName("Обновление Certificate, по несуществующему id, ошибка")
    void update_shouldThrowEntityNotFoundException() {
        Long id = 1L;
        CertificateDto inputDto = new CertificateDto();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.update(id, inputDto));
    }

    @Test
    @DisplayName("Поиск всех Certificate по списку id, успешно")
    void findAllById_shouldReturnCertificates() {
        List<Long> ids = List.of(1L, 2L);
        List<CertificateEntity> entities = List.of(new CertificateEntity());
        List<CertificateDto> dtos = List.of(new CertificateDto());

        when(repository.findAllById(ids)).thenReturn(entities);
        when(mapper.toDtoList(entities)).thenReturn(dtos);

        List<CertificateDto> result = service.findAllById(ids);

        assertEquals(dtos, result);
    }

    @Test
    @DisplayName("Поиск всех Certificate по пустому списку id, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenIdsListIsEmpty() {
        List<Long> ids = List.of();

        when(repository.findAllById(ids)).thenReturn(List.of());

        List<CertificateDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Поиск всех Certificate по списку id, некоторые не найдены, возвращает пустой список")
    void findAllById_shouldReturnEmptyList_whenEntitiesNotFound() {
        List<Long> ids = List.of(1L, 2L);

        when(repository.findAllById(ids)).thenReturn(List.of());

        List<CertificateDto> result = service.findAllById(ids);

        assertTrue(result.isEmpty());
    }
}