package org.docencia.hotel.services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.docencia.hotel.domain.entity.Booking;
import org.docencia.hotel.mapper.jpa.BookingMapper;
import org.docencia.hotel.domain.repository.BookingRepository;

import org.docencia.hotel.services.interfaces.BookingService;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

/**
 * @author prorix
 * @version 1.0.0
 *          Interfaz con los metodos a realizar
 */
@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository repository;
    private final BookingMapper mapper;

    public BookingServiceImpl(BookingRepository repository, BookingMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public Booking findById(Long id) {
        return mapper.toDomain(repository.findById(id).orElse(null));
    }

    @Override
    public Set<Booking> findAll() {
        return mapper.toDomain(new HashSet<>(repository.findAll()));
    }

    @Override
    @Transactional
    public boolean deleteById(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    @Override
    @Transactional
    public Booking save(Booking booking) {
        if (booking.getId() == null) {
            booking.setId(UUID.randomUUID().getLeastSignificantBits());
        }
        return mapper.toDomain(repository.save(mapper.toEntity(booking)));
    }

    @Override
    public Booking findByRoomIdAndDateRange(Long roomId, LocalDate startDate, LocalDate endDate) {
        List<Booking> bookings = new ArrayList<>(
                mapper.toDomain(repository.findByRoomIdAndDateRange(roomId, startDate, endDate)));
        return bookings.get(0);
    }

}
