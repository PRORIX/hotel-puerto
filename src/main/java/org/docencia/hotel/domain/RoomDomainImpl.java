package org.docencia.hotel.domain;

import java.util.Set;

import org.docencia.hotel.domain.interfaces.RoomDomain;
import org.docencia.hotel.domain.entity.Room;
import org.docencia.hotel.services.interfaces.RoomService;
import org.springframework.stereotype.Service;

/**
 * @author prorix
 * @version 1.0.0
 *          Clase de implemntacion de los metodos de Room
 */
@Service
public class RoomDomainImpl implements RoomDomain {

    private final RoomService service;

    public RoomDomainImpl(RoomService service) {
        this.service = service;
    }

    @Override
    public boolean existsById(Long id) {
        return service.existsById(id);
    }

    @Override
    public Room findById(Long id) {
        return service.findById(id);
    }

    @Override
    public Set<Room> findAll() {
        return service.findAll();
    }

    @Override
    public Room save(Room room) {
        return service.save(room);

    }

    @Override
    public boolean deleteById(Long id) {
        return service.deleteById(id);
    }

    @Override
    public Room findByHotelId(Long hotelId) {
        return service.findByHotelId(hotelId);
    }
}
