package com.hmis.service.impl;

import com.hmis.dto.OpdTicketDto;
import com.hmis.model.OpdTicket;
import com.hmis.repository.OpdTicketRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.modelmapper.ModelMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class OpdTicketServiceImplTest {

    @Mock
    private OpdTicketRepository opdTicketRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private OpdTicketServiceImpl opdTicketService;

    @Test
    @DisplayName("shouldCreateOpdTicket_whenValidInput")
    void shouldCreateOpdTicket_whenValidInput() {
        // Given
        OpdTicketDto opdTicketDto = new OpdTicketDto();
        opdTicketDto.setPatientName("Test Patient");

        OpdTicket opdTicket = new OpdTicket();
        opdTicket.setPatientName("Test Patient");

        when(modelMapper.map(opdTicketDto, OpdTicket.class)).thenReturn(opdTicket);
        when(modelMapper.map(opdTicket, OpdTicketDto.class)).thenReturn(opdTicketDto);
        when(opdTicketRepository.save(any(OpdTicket.class))).thenReturn(opdTicket);


        // When
        OpdTicketDto createdTicketDto = opdTicketService.createOpdTicket(opdTicketDto);

        // Then
        assertNotNull(createdTicketDto);
        assertEquals("Test Patient", createdTicketDto.getPatientName());

        verify(modelMapper, times(1)).map(opdTicketDto, OpdTicket.class);
        verify(opdTicketRepository, times(1)).save(any(OpdTicket.class));
        verify(modelMapper, times(1)).map(any(OpdTicket.class), eq(OpdTicketDto.class));
        verifyNoMoreInteractions(modelMapper, opdTicketRepository);
    }
}