package com.hmis.repository;

import com.hmis.model.OpdTicket;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OpdTicketRepository extends MongoRepository<OpdTicket, String> {

}