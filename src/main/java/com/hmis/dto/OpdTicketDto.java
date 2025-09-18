package com.hmis.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OpdTicketDto {
    private String id;
    // Add other patient details as needed (name, age, etc.)
    private String patientName;

}