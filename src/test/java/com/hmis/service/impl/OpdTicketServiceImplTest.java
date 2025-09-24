package com.hmis.service.impl;

import com.hmis.dto.OpdTicketDto;
import com.hmis.model.OpdTicket;
import com.hmis.repository.OpdTicketRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class OpdTicketServiceImplTest {

    @Mock
    private OpdTicketRepository opdTicketRepository;

    @InjectMocks
    private OpdTicketServiceImpl opdTicketService;

    @Test
    void shouldCreateOpdTicket_whenValidDtoProvided() {
        OpdTicketDto opdTicketDto = new OpdTicketDto();
        opdTicketDto.setPatientId("patient123");

        OpdTicket opdTicket = new OpdTicket();
        opdTicket.setPatientId("patient123");

        when(opdTicketRepository.save(any(OpdTicket.class))).thenReturn(opdTicket);

        OpdTicketDto createdTicketDto = opdTicketService.createOpdTicket(opdTicketDto);

        assertEquals("patient123", createdTicketDto.getPatientId());

        Mockito.verify(opdTicketRepository).save(any(OpdTicket.class));
        Mockito.verifyNoMoreInteractions(opdTicketRepository); //check interactions
    }
}