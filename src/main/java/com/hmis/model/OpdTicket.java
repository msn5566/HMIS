package com.hmis.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "opd_tickets") // Specify collection name if needed
public class OpdTicket {

    @Id
    private String id;

    private String patientName;

    // Add other fields as required.
}