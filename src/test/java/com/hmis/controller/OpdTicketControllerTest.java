package com.hmis.controller;

// Required imports (Mockito, JUnit, Spring Test, etc.)
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hmis.dto.OpdTicketDto;
import com.hmis.service.OpdTicketService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class OpdTicketControllerTest {

    private MockMvc mockMvc;
    @Mock
    private OpdTicketService opdTicketService;
    @InjectMocks
    private OpdTicketController opdTicketController;
    private ObjectMapper objectMapper;


    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        mockMvc = MockMvcBuilders.standaloneSetup(opdTicketController).build();
    }

    @Test
    void shouldCreateOpdTicket_whenValidInput() throws Exception {
        OpdTicketDto opdTicketDto = new OpdTicketDto();
        opdTicketDto.setPatientId("patient123");

        OpdTicketDto createdTicketDto = new OpdTicketDto();
        createdTicketDto.setPatientId("patient123");

        when(opdTicketService.createOpdTicket(any(OpdTicketDto.class))).thenReturn(createdTicketDto);


        mockMvc.perform(post("/opd-tickets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(opdTicketDto)))
                .andExpect(status().isCreated());

        Mockito.verify(opdTicketService).createOpdTicket(any(OpdTicketDto.class));
        Mockito.verifyNoMoreInteractions(opdTicketService); //check interactions
    }



}