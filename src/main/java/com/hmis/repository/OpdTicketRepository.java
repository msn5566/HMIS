package com.hmis.repository;

import com.hmis.model.OpdTicket;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OpdTicketRepository extends MongoRepository<OpdTicket, String> {

}