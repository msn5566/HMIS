package com.hmis.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "opd_tickets")
public class OpdTicket {

    @Id
    private String id;
    private String patientName;
    // Add other fields as needed (OPD number, date, etc.)

}