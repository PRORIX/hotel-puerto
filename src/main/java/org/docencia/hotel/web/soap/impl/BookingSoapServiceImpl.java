package org.docencia.hotel.web.soap.impl;

import java.time.LocalDate;
import java.util.Set;

import org.docencia.hotel.domain.interfaces.BookingDomain;
import org.docencia.hotel.domain.entity.Booking;
import org.docencia.hotel.web.soap.BookingSoapService;
import org.springframework.stereotype.Service;

import jakarta.jws.WebService;

@Service
@WebService(
        endpointInterface = "org.docencia.hotel.web.soap.BookingSoapService",
        targetNamespace = "http://hotel.docencia.org/ws",
        serviceName = "BookingSoapService",
        portName = "BookingSoapPort"
)
public class BookingSoapServiceImpl implements BookingSoapService {

    private final BookingDomain bookingDomain;

    public BookingSoapServiceImpl(BookingDomain bookingDomain) {
        this.bookingDomain = bookingDomain;
    }

    @Override
    public Booking getBookingById(Long id) {
        return bookingDomain.findById(id);
    }

    @Override
    public Booking saveBooking(Booking booking) {
        return bookingDomain.save(booking);
    }

    @Override
    public Set<Booking> findAllBooking() {
        return bookingDomain.findAll();
    }

    @Override
    public boolean deleteBookingById(Long id) {
        return bookingDomain.deleteById(id);
    }

    @Override
    public Booking findByRoomIdAndDateRange(Long roomId, LocalDate checkin, LocalDate checkout) {
        return bookingDomain.findByRoomIdAndDateRange(roomId, checkin, checkout);
    }
}

