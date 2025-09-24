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

// Mockito static imports
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

// Jackson imports (if testing JSON serialization)

// Jakarta imports (if testing XML/validation)


import com.hmis.dto.OpdTicketDto;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class OpdTicketServiceImplTest {

    @InjectMocks
    private OpdTicketServiceImpl opdTicketService;


    @Test
    @DisplayName("shouldCreateNewOpdTicket_whenValidDto")
    void shouldCreateNewOpdTicket_whenValidDto() {
        OpdTicketDto opdTicketDto = new OpdTicketDto("test");
        OpdTicketDto createdTicket = opdTicketService.createOpdTicket(opdTicketDto);

        assertEquals(opdTicketDto,createdTicket);

    }
}