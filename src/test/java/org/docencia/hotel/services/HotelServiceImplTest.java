package org.docencia.hotel.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.Optional;
import java.util.Set;

import org.docencia.hotel.domain.entity.Hotel;
import org.docencia.hotel.domain.repository.HotelRepository;
import org.docencia.hotel.mapper.jpa.HotelMapper;
import org.docencia.hotel.persistence.jpa.HotelEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class HotelServiceImplTest {

    @Mock
    private HotelRepository repository;

    @Mock
    private HotelMapper mapper;

    @InjectMocks
    private HotelServiceImpl service;

    @Test
    void testFindAll() {
        HotelEntity entity = new HotelEntity();
        entity.setId(1L);
        Hotel hotel = new Hotel();
        hotel.setId(1L);

        when(repository.findAll()).thenReturn(Collections.singletonList(entity));
        when(mapper.toDomain(any(Set.class))).thenReturn(Collections.singleton(hotel));

        Set<Hotel> result = service.findAll();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        HotelEntity entity = new HotelEntity();
        entity.setId(1L);
        Hotel hotel = new Hotel();
        hotel.setId(1L);

        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(hotel);

        Hotel result = service.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void testSave() {
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");

        HotelEntity entityToSave = new HotelEntity();
        entityToSave.setName("Test Hotel");

        HotelEntity savedEntity = new HotelEntity();
        savedEntity.setId(1L);
        savedEntity.setName("Test Hotel");

        Hotel savedHotel = new Hotel();
        savedHotel.setId(1L);
        savedHotel.setName("Test Hotel");

        when(mapper.toEntity(hotel)).thenReturn(entityToSave);
        when(repository.save(entityToSave)).thenReturn(savedEntity);
        when(mapper.toDomain(savedEntity)).thenReturn(savedHotel);

        Hotel result = service.save(hotel);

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
}
