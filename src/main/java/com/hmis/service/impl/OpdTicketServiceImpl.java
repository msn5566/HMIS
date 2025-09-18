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
        // Convert DTO to entity
        OpdTicket opdTicket = new OpdTicket();
        opdTicket.setPatientName(opdTicketDto.getPatientName()); // Map other fields accordingly
        // Additional logic for generating OPD ticket number can be added here

        // Save to database
        OpdTicket savedTicket = opdTicketRepository.save(opdTicket);

        // Convert entity back to DTO (if needed) and return
        return OpdTicketDto.builder()
                .id(savedTicket.getId())
                .patientName(savedTicket.getPatientName()) // Map other fields accordingly
                .build();
    }
}