package com.fiabilidev.controller.contracts;

import com.fiabilidev.dto.contracts.ContractTemplateDTO;
import com.fiabilidev.service.contracts.ContractTemplateService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.any;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

class ContractTemplateControllerTest {

    private ContractTemplateService contractTemplateService;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        contractTemplateService = Mockito.mock(ContractTemplateService.class);
        ContractTemplateController contractTemplateController =
                new ContractTemplateController(contractTemplateService);
        mockMvc = MockMvcBuilders.standaloneSetup(contractTemplateController).build();
    }

    @Test
    void testCreateContractTemplate_Success() throws Exception {
        // Arrange
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        contractTemplateDTO.setName("Template 1");
        ContractTemplateDTO createdTemplate = new ContractTemplateDTO();
        createdTemplate.setName("Template 1");
        when(contractTemplateService.createContractTemplate(contractTemplateDTO)).thenReturn(createdTemplate);

        // Act & Assert
        mockMvc.perform(post("/api/contract-templates")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Template 1\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Template 1"));

        verify(contractTemplateService, times(1)).createContractTemplate(any(ContractTemplateDTO.class));
    }

    @Test
    void testGetAllContractTemplates_Success() throws Exception {
        // Arrange
        ContractTemplateDTO template1 = new ContractTemplateDTO();
        ContractTemplateDTO template2 = new ContractTemplateDTO();
        List<ContractTemplateDTO> templates = Arrays.asList(template1, template2);
        when(contractTemplateService.getAllContractTemplates()).thenReturn(templates);

        // Act & Assert
        mockMvc.perform(get("/api/contract-templates")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));

        verify(contractTemplateService, times(1)).getAllContractTemplates();
    }

    @Test
    void testGetContractTemplateById_Success() throws Exception {
        // Arrange
        Long id = 1L;
        ContractTemplateDTO template = new ContractTemplateDTO();
        template.setId(id);
        when(contractTemplateService.getContractTemplateById(id)).thenReturn(template);

        // Act & Assert
        mockMvc.perform(get("/api/contract-templates/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));

        verify(contractTemplateService, times(1)).getContractTemplateById(id);
    }

    @Test
    void testUpdateContractTemplate_Success() throws Exception {
        // Arrange
        Long id = 1L;
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        ContractTemplateDTO updatedTemplate = new ContractTemplateDTO();
        contractTemplateDTO.setName("Updated Template");
        updatedTemplate.setName("Updated Template");
        when(contractTemplateService.updateContractTemplate(id, contractTemplateDTO)).thenReturn(updatedTemplate);

        // Act & Assert
        mockMvc.perform(put("/api/contract-templates/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Updated Template\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Template"));

        verify(contractTemplateService, times(1)).updateContractTemplate(eq(id),
                any(ContractTemplateDTO.class));
    }

    @Test
    void testDeleteContractTemplate_Success() throws Exception {
        // Arrange
        Long id = 1L;
        doNothing().when(contractTemplateService).deleteContractTemplate(id);

        // Act & Assert
        mockMvc.perform(delete("/api/contract-templates/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        verify(contractTemplateService, times(1)).deleteContractTemplate(id);
    }
}
