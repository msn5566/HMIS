package com.hmis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OpdTicketDto {
    // Add required fields for OPD ticket here (e.g., patient details, etc.)
    private String patientName;

}