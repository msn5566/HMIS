package com.hmis.controller;

import com.hmis.dto.OpdTicketDto;
import com.hmis.service.OpdTicketService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/opd-tickets")
@Tag(name = "OPD Ticket", description = "OPD ticket management APIs")
@RequiredArgsConstructor
public class OpdTicketController {

    private final OpdTicketService opdTicketService;

    @PostMapping
    @Operation(summary = "Create a new OPD ticket", description = "Creates a new OPD ticket based on the provided patient details.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "OPD ticket created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<OpdTicketDto> createOpdTicket(@Valid @RequestBody OpdTicketDto opdTicketDto) {
        OpdTicketDto createdTicket = opdTicketService.createOpdTicket(opdTicketDto);
        return new ResponseEntity<>(createdTicket, HttpStatus.CREATED);
    }
}