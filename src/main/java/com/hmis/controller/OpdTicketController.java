package com.hmis.controller;

import com.hmis.dto.OpdTicketDto;
import com.hmis.service.OpdTicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/opd-tickets")
public class OpdTicketController {

    private final OpdTicketService opdTicketService;

    public OpdTicketController(OpdTicketService opdTicketService) {
        this.opdTicketService = opdTicketService;
    }

    @PostMapping
    public ResponseEntity<OpdTicketDto> createOpdTicket(@RequestBody OpdTicketDto opdTicketDto) {
        OpdTicketDto createdTicket = opdTicketService.createOpdTicket(opdTicketDto);
        return new ResponseEntity<>(createdTicket, HttpStatus.CREATED);
    }
}