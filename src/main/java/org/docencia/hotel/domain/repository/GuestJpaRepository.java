package org.docencia.hotel.domain.repository;

import org.docencia.hotel.persistence.jpa.GuestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
/**
 * @author prorix
 * @version 1.0.0
 * Interfaz para hacer el contrato con Jpa
 */
@Repository
public interface GuestJpaRepository  extends JpaRepository<GuestEntity, Long>{
}


