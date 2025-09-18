package com.hmis.controller;

// Mockito imports
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.ArgumentCaptor;

// JUnit 5 imports
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.*;

// Spring Test imports (for controller tests)
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Mockito static imports
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

// Jackson imports (if testing JSON serialization)
import com.fasterxml.jackson.databind.ObjectMapper;

// Jakarta imports (if testing XML/validation)
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;


import com.hmis.dto.OpdTicketDto;
import com.hmis.service.OpdTicketService;
import org.springframework.http.MediaType;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class OpdTicketControllerTest {

    @Mock
    private OpdTicketService opdTicketService;

    @InjectMocks
    private OpdTicketController opdTicketController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(opdTicketController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    @DisplayName("shouldCreateOpdTicket_whenValidInput")
    void shouldCreateOpdTicket_whenValidInput() throws Exception {
        OpdTicketDto requestDto = OpdTicketDto.builder().patientName("Test Patient").build();
        OpdTicketDto createdTicket = OpdTicketDto.builder().id("123").patientName("Test Patient").build();

        when(opdTicketService.createOpdTicket(any(OpdTicketDto.class))).thenReturn(createdTicket);

        mockMvc.perform(post("/api/opd-tickets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value("123"))
                .andExpect(jsonPath("$.patientName").value("Test Patient"));

        verify(opdTicketService, times(1)).createOpdTicket(any(OpdTicketDto.class));
        verifyNoMoreInteractions(opdTicketService); // Optional: good practice for ensuring no unintended calls
    }



}