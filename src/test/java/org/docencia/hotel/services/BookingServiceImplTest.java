package org.docencia.hotel.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;

import org.docencia.hotel.domain.entity.Booking;
import org.docencia.hotel.domain.repository.BookingRepository;
import org.docencia.hotel.mapper.jpa.BookingMapper;
import org.docencia.hotel.persistence.jpa.BookingEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BookingServiceImplTest {

    @Mock
    private BookingRepository repository;

    @Mock
    private BookingMapper mapper;

    @InjectMocks
    private BookingServiceImpl service;

    @Test
    void testFindAll() {
        BookingEntity entity = new BookingEntity();
        entity.setId(1L);
        Booking booking = new Booking();
        booking.setId(1L);

        when(repository.findAll()).thenReturn(Collections.singletonList(entity));
        when(mapper.toDomain(any(Set.class))).thenReturn(Collections.singleton(booking));

        Set<Booking> result = service.findAll();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        BookingEntity entity = new BookingEntity();
        entity.setId(1L);
        Booking booking = new Booking();
        booking.setId(1L);

        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(booking);

        Booking result = service.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void testSave() {
        Booking booking = new Booking();

        BookingEntity entityToSave = new BookingEntity();

        BookingEntity savedEntity = new BookingEntity();
        savedEntity.setId(1L);

        Booking savedBooking = new Booking();
        savedBooking.setId(1L);

        when(mapper.toEntity(booking)).thenReturn(entityToSave);
        when(repository.save(entityToSave)).thenReturn(savedEntity);
        when(mapper.toDomain(savedEntity)).thenReturn(savedBooking);

        Booking result = service.save(booking);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository, times(1)).save(entityToSave);
    }

    @Test
    void testDeleteById_Exists() {
        when(repository.existsById(1L)).thenReturn(true);
        doNothing().when(repository).deleteById(1L);

        boolean result = service.deleteById(1L);

        assertTrue(result);
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteById_NotExists() {
        when(repository.existsById(1L)).thenReturn(false);

        boolean result = service.deleteById(1L);

        assertFalse(result);
        verify(repository, times(0)).deleteById(1L);
    }

    @Test
    void testFindByRoomIdAndDateRange() {
        Long roomId = 1L;
        LocalDate start = LocalDate.now();
        LocalDate end = LocalDate.now().plusDays(1);

        BookingEntity entity = new BookingEntity();
        entity.setId(1L);

        Booking booking = new Booking();
        booking.setId(1L);

        when(repository.findByRoomIdAndDateRange(roomId, start, end)).thenReturn(Collections.singleton(entity));
        when(mapper.toDomain(any(Set.class))).thenReturn(Collections.singleton(booking));

        Booking result = service.findByRoomIdAndDateRange(roomId, start, end);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository, times(1)).findByRoomIdAndDateRange(roomId, start, end);
    }
}
