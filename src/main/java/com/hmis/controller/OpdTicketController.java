package com.hmis.controller;

import com.hmis.dto.OpdTicketDto;
import com.hmis.service.OpdTicketService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "OPD Ticket", description = "OPD ticket management APIs")
@RestController
@RequestMapping("/api/opd-tickets")
@RequiredArgsConstructor
public class OpdTicketController {

    private final OpdTicketService opdTicketService;

    @Operation(summary = "Create a new OPD ticket")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "OPD ticket created successfully",
                    content = {@Content(mediaType = "application/json",
                            schema = @Schema(implementation = OpdTicketDto.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid patient details")
    })
    @PostMapping
    public ResponseEntity<OpdTicketDto> createOpdTicket(@RequestBody OpdTicketDto opdTicketDto) {
        OpdTicketDto createdTicket = opdTicketService.createOpdTicket(opdTicketDto);
        return new ResponseEntity<>(createdTicket, HttpStatus.CREATED);
    }
}