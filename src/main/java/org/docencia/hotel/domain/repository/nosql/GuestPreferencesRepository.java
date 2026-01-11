package org.docencia.hotel.domain.repository.nosql;

import org.docencia.hotel.domain.entity.nosql.GuestPreferencesDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
/**
 * @author prorix
 * @version 1.0.0
 * Interfaz para hacer el contrato con Mongo
 */
@Repository
public interface GuestPreferencesRepository extends MongoRepository<GuestPreferencesDocument, Long>{
}


