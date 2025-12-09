package com.bank.publicinfo.controller;

import com.bank.publicinfo.dto.BranchDto;
import com.bank.publicinfo.service.BranchService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import javax.persistence.EntityNotFoundException;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@WebMvcTest(BranchController.class)
class BranchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BranchService service;

    @Test
    @DisplayName("Поиск по id, успешно")
    void read_shouldReturnBranch() throws Exception {
        Long id = 1L;
        BranchDto dto = new BranchDto();

        when(service.findById(id)).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.get("/branch/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск по несуществующему id, ошибка")
    void read_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 67L;

        when(service.findById(id)).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.get("/branch/{id}", id))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("Создание Branch, успешно")
    void create_shouldReturnBranch() throws Exception {
        BranchDto dto = new BranchDto();

        when(service.create(any(BranchDto.class))).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.post("/branch/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Создание Branch с некорректными данными, ошибка")
    void create_shouldReturnBadRequestForInvalidInput() throws Exception {
        when(service.create(any(BranchDto.class))).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.post("/branch/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"invalidField\": \"invalidValue\"}"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    @DisplayName("Обновление Branch по id, успешно")
    void update_shouldReturnBranch() throws Exception {
        Long id = 1L;
        BranchDto dto = new BranchDto();

        when(service.update(eq(id), any(BranchDto.class))).thenReturn(dto);

        mockMvc.perform(MockMvcRequestBuilders.put("/branch/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Обновление Branch по несуществующему id, ошибка")
    void update_shouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Long id = 67L;

        when(service.update(eq(id), any(BranchDto.class))).thenThrow(new EntityNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.put("/branch/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("Обновление Branch с некорректными данными, ошибка")
    void update_shouldReturnBadRequestForInvalidInput() throws Exception {
        Long id = 1L;

        when(service.update(eq(id), any(BranchDto.class))).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.put("/branch/update/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"invalidField\": \"invalidValue\"}"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    @DisplayName("Поиск всех Branch по списку id, успешно")
    void readAll_shouldReturnBranches() throws Exception {
        List<BranchDto> dtos = List.of(new BranchDto());

        when(service.findAllById(anyList())).thenReturn(dtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/branch/read/all")
                        .param("ids", "1", "2"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("Поиск всех Branch с некорректными id, ошибка")
    void readAll_shouldReturnBadRequestForInvalidIds() throws Exception {
        when(service.findAllById(anyList())).thenThrow(new IllegalArgumentException());

        mockMvc.perform(MockMvcRequestBuilders.get("/branch/read/all")
                        .param("ids", "invalid", "2"))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

}