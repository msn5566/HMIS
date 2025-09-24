package com.hmis.service.impl;

import com.hmis.dto.OpdTicketDto;
import com.hmis.model.OpdTicket;
import com.hmis.repository.OpdTicketRepository;
import com.hmis.service.OpdTicketService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OpdTicketServiceImpl implements OpdTicketService {

    private final OpdTicketRepository opdTicketRepository;
    private final ModelMapper modelMapper;

    @Override
    public OpdTicketDto createOpdTicket(OpdTicketDto opdTicketDto) {
        OpdTicket opdTicket = modelMapper.map(opdTicketDto, OpdTicket.class);
        OpdTicket savedTicket = opdTicketRepository.save(opdTicket);
        return modelMapper.map(savedTicket, OpdTicketDto.class);
    }
}