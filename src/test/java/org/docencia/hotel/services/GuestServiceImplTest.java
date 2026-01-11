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

import org.docencia.hotel.domain.entity.Guest;
import org.docencia.hotel.domain.entity.nosql.GuestPreferencesDocument;
import org.docencia.hotel.domain.repository.GuestJpaRepository;
import org.docencia.hotel.domain.repository.nosql.GuestPreferencesRepository;
import org.docencia.hotel.mapper.jpa.GuestMapper;
import org.docencia.hotel.mapper.nosql.GuestPreferencesMapper;
import org.docencia.hotel.model.nosql.GuestPreferences;
import org.docencia.hotel.persistence.jpa.GuestEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GuestServiceImplTest {

    @Mock
    private GuestJpaRepository repository;

    @Mock
    private GuestMapper mapper;

    @Mock
    private GuestPreferencesMapper mapperPreferences;

    @Mock
    private GuestPreferencesRepository repositoryPreferences;

    @InjectMocks
    private GuestServiceImpl service;

    @Test
    void testFindAll() {
        GuestEntity entity = new GuestEntity();
        entity.setId(1L);
        Guest guest = new Guest();
        guest.setId(1L);

        when(repository.findAll()).thenReturn(Collections.singletonList(entity));
        when(mapper.toDomain(any(Set.class))).thenReturn(Collections.singleton(guest));

        Set<Guest> result = service.findAll();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        GuestEntity entity = new GuestEntity();
        entity.setId(1L);
        Guest guest = new Guest();
        guest.setId(1L);

        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(guest);

        Guest result = service.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void testSave() {
        Guest guest = new Guest();
        guest.setFullName("Test Guest");

        GuestEntity entityToSave = new GuestEntity();
        // entityToSave might have ID null initially if generated, but here let's assume
        // simple mapping
        entityToSave.setFullName("Test Guest");

        GuestEntity savedEntity = new GuestEntity();
        savedEntity.setId(1L);
        savedEntity.setFullName("Test Guest");

        Guest savedGuest = new Guest();
        savedGuest.setId(1L);
        savedGuest.setFullName("Test Guest");

        when(mapper.toEntity(guest)).thenReturn(entityToSave);
        when(repository.save(entityToSave)).thenReturn(savedEntity);
        when(mapper.toDomain(savedEntity)).thenReturn(savedGuest);

        Guest result = service.save(guest);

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
    void testSavePreferences() {
        Long guestId = 1L;
        GuestPreferences prefs = new GuestPreferences();
        prefs.setGuestId(guestId);

        GuestPreferencesDocument doc = new GuestPreferencesDocument();
        doc.setGuestId(guestId);

        when(mapperPreferences.toDocument(prefs)).thenReturn(doc);
        when(repositoryPreferences.save(doc)).thenReturn(doc);
        when(mapperPreferences.toDomain(doc)).thenReturn(prefs);

        GuestPreferences result = service.savePreferences(guestId, prefs);

        assertNotNull(result);
        assertEquals(guestId, result.getGuestId());
        verify(repositoryPreferences, times(1)).save(doc);
    }
}
