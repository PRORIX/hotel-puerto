package org.docencia.hotel.domain;

import java.util.Set;

import org.docencia.hotel.domain.interfaces.HotelDomain;
import org.docencia.hotel.domain.entity.Hotel;
import org.docencia.hotel.services.interfaces.HotelService;
import org.springframework.stereotype.Service;

/**
 * @author prorix
 * @version 1.0.0
 *          Clase de implemntacion de los metodos de Hotel
 */
@Service
public class HotelDomainImpl implements HotelDomain {

    private final HotelService service;

    public HotelDomainImpl(HotelService service) {
        this.service = service;
    }

    @Override
    public boolean existsById(Long id) {
        return service.existsById(id);
    }

    @Override
    public Hotel findById(Long id) {
        return service.findById(id);
    }

    @Override
    public Set<Hotel> findAll() {
        return service.findAll();
    }

    @Override
    public Hotel save(Hotel hotel) {
        return service.save(hotel);
    }

    @Override
    public boolean deleteById(Long id) {
        return service.deleteById(id);
    }
}
