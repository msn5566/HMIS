package com.hmis.service.impl;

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
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;

import com.hmis.dto.OpdTicketDto;
import com.hmis.model.OpdTicket;
import com.hmis.repository.OpdTicketRepository;
import org.junit.jupiter.api.extension.ExtendWith;


@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class OpdTicketServiceImplTest {


    @Mock
    private OpdTicketRepository opdTicketRepository;

    @InjectMocks
    private OpdTicketServiceImpl opdTicketService;

    @Test
    @DisplayName("shouldCreateOpdTicket_whenValidInput")
    void shouldCreateOpdTicket_whenValidInput() {

        OpdTicketDto opdTicketDto = OpdTicketDto.builder()
                .patientName("test")
                .build();
        OpdTicket opdTicket = OpdTicket.builder()
                .patientName("test")
                .build();
        when(opdTicketRepository.save(any(OpdTicket.class))).thenReturn(opdTicket);

        OpdTicketDto createdTicket = opdTicketService.createOpdTicket(opdTicketDto);

        assertNotNull(createdTicket);

        assertEquals("test", createdTicket.getPatientName());


    }
}