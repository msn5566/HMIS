package com.hmis.service.impl;

import com.hmis.dto.OpdTicketDto;
import com.hmis.model.OpdTicket;
import com.hmis.repository.OpdTicketRepository;
import com.hmis.service.OpdTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OpdTicketServiceImpl implements OpdTicketService {

    private final OpdTicketRepository opdTicketRepository;

    @Override
    public OpdTicketDto createOpdTicket(OpdTicketDto opdTicketDto) {
        OpdTicket opdTicket = new OpdTicket();
        // Map DTO to entity (e.g., opdTicket.setPatientId(opdTicketDto.getPatientId());)
        opdTicket.setPatientId(opdTicketDto.getPatientId());
        OpdTicket savedTicket = opdTicketRepository.save(opdTicket);
        // Map saved entity back to DTO and return
        OpdTicketDto savedTicketDto = new OpdTicketDto();
        savedTicketDto.setPatientId(savedTicket.getPatientId());
        return savedTicketDto;
    }
}