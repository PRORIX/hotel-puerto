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
import java.util.List;

import org.docencia.hotel.domain.entity.Room;
import org.docencia.hotel.domain.repository.RoomRepository;
import org.docencia.hotel.mapper.jpa.RoomMapper;
import org.docencia.hotel.persistence.jpa.RoomEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RoomServiceImplTest {

    @Mock
    private RoomRepository repository;

    @Mock
    private RoomMapper mapper;

    @InjectMocks
    private RoomServiceImpl service;

    @Test
    void testFindAll() {
        RoomEntity entity = new RoomEntity();
        entity.setId(1L);
        Room room = new Room();
        room.setId(1L);

        when(repository.findAll()).thenReturn(Collections.singletonList(entity));
        when(mapper.toDomain(any(Set.class))).thenReturn(Collections.singleton(room));

        Set<Room> result = service.findAll();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        RoomEntity entity = new RoomEntity();
        entity.setId(1L);
        Room room = new Room();
        room.setId(1L);

        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(room);

        Room result = service.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void testSave() {
        Room room = new Room();
        room.setNumber("101");

        RoomEntity entityToSave = new RoomEntity();
        entityToSave.setNumber("101");

        RoomEntity savedEntity = new RoomEntity();
        savedEntity.setId(1L);
        savedEntity.setNumber("101");

        Room savedRoom = new Room();
        savedRoom.setId(1L);
        savedRoom.setNumber("101");

        when(mapper.toEntity(room)).thenReturn(entityToSave);
        when(repository.save(entityToSave)).thenReturn(savedEntity);
        when(mapper.toDomain(savedEntity)).thenReturn(savedRoom);

        Room result = service.save(room);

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
    void testFindByHotelId() {
        Long hotelId = 1L;
        RoomEntity entity = new RoomEntity();
        entity.setId(1L);

        Room room = new Room();
        room.setId(1L);

        // Mock repository returning List<RoomEntity>
        when(repository.findByHotelId(hotelId)).thenReturn(Collections.singletonList(entity));
        // Mock mapper: service code does:
        // mapper.toDomain(repository.findByHotelId(hotelId).get(0))
        // So mapper.toDomain(RoomEntity)
        when(mapper.toDomain(entity)).thenReturn(room);

        Room result = service.findByHotelId(hotelId);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository, times(1)).findByHotelId(hotelId);
    }
}
