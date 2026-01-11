package org.docencia.hotel.domain.repository;

import java.util.List;

import org.docencia.hotel.persistence.jpa.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author prorix
 * @version 1.0.0
 * Interfaz para hacer el contrato con Jpa
 */
@Repository
public interface RoomRepository extends JpaRepository<RoomEntity, Long>{
    List<RoomEntity> findByHotelId(Long id);
}


