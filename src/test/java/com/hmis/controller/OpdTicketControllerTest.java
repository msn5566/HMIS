package com.hmis.controller;

// Mockito imports
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.ArgumentCaptor;

// JUnit 5 imports
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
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
//import jakarta.xml.bind.JAXBContext;
//import jakarta.xml.bind.Marshaller;
//import jakarta.xml.bind.Unmarshaller;
//import jakarta.validation.ConstraintViolation;
//import jakarta.validation.Validator;

import com.hmis.dto.OpdTicketDto;
import com.hmis.service.OpdTicketService;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.http.MediaType;


@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class OpdTicketControllerTest {

    private MockMvc mockMvc;

    @Mock
    private OpdTicketService opdTicketService;

    @InjectMocks
    private OpdTicketController opdTicketController;

    private ObjectMapper objectMapper = new ObjectMapper();


    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(opdTicketController).build();
    }

    @Test
    @DisplayName("shouldCreateOpdTicket_whenValidInput")
    public void shouldCreateOpdTicket_whenValidInput() throws Exception {
        // Given
        OpdTicketDto opdTicketDto = new OpdTicketDto();
        opdTicketDto.setPatientName("Test Patient");
        OpdTicketDto createdTicketDto = new OpdTicketDto();
        createdTicketDto.setPatientName("Test Patient");

        when(opdTicketService.createOpdTicket(any(OpdTicketDto.class))).thenReturn(createdTicketDto);

        // When & Then
        mockMvc.perform(post("/opd-tickets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(opdTicketDto)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.patientName").value("Test Patient"));

        verify(opdTicketService, times(1)).createOpdTicket(any(OpdTicketDto.class));
        verifyNoMoreInteractions(opdTicketService);

    }


}