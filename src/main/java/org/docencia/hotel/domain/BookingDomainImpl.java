package org.docencia.hotel.domain;

import java.time.LocalDate;
import java.util.Set;

import org.docencia.hotel.domain.interfaces.BookingDomain;
import org.docencia.hotel.domain.entity.Booking;
import org.docencia.hotel.services.interfaces.BookingService;
import org.springframework.stereotype.Service;

/**
 * @author prorix
 * @version 1.0.0
 *          Clase de implemntacion de los metodos de Booking
 */
@Service
public class BookingDomainImpl implements BookingDomain {

    private final BookingService service;

    public BookingDomainImpl(BookingService service) {
        this.service = service;
    }

    @Override
    public boolean existsById(Long id) {
        return service.existsById(id);
    }

    @Override
    public Booking findById(Long id) {
        return service.findById(id);
    }

    @Override
    public Set<Booking> findAll() {
        return service.findAll();
    }

    @Override
    public Booking save(Booking booking) {
        return service.save(booking);
    }

    @Override
    public boolean deleteById(Long id) {
        return service.deleteById(id);
    }

    @Override
    public Booking findByRoomIdAndDateRange(Long roomId, LocalDate checkin, LocalDate checkout) {
        return service.findByRoomIdAndDateRange(roomId, checkin, checkout);
    }
}
