package org.docencia.hotel.services.interfaces;

import java.time.LocalDate;
import java.util.Set;

import org.docencia.hotel.domain.entity.Booking;

/**
 * @author prorix
 * @version 1.0.0
 * Interfaz con los metodos a realizar
 */
public interface BookingService {
    /**
     * Metodo que comprueba si existe una reserva con el ID especificado.
     * @param id ID de la reserva a buscar
     * @return true si la reserva existe, false en caso contrario
     */
    boolean existsById(Long id);

    /**
     * Metodo que busca y devuelve una reserva por su ID.
     * @param id ID de la reserva a buscar
     * @return la reserva si existe, null en caso contrario
     */
    Booking findById(Long id);

    /**
     * Metodo que devuelve un conjunto con todas las reservas registradas.
     * @return conjunto de todas las reservas
     */
    Set<Booking> findAll();

    /**
     * Metodo que guarda una reserva nueva o actualiza una existente.
     * @param booking reserva a guardar o actualizar
     * @return la reserva guardada o actualizada
     */
    Booking save(Booking booking);

    /**
     * Metodo que elimina una reserva por su ID.
     * @param id ID de la reserva a eliminar
     * @return true si la eliminación fue exitosa, false en caso contrario
     */
    boolean deleteById(Long id);

    /**
     * Metodo que busca una reserva para una habitación específica en un rango de fechas.
     * @param roomId ID de la habitación
     * @param checkin fecha de entrada en formato String
     * @param checkout fecha de salida en formato String
     * @return la reserva encontrada, null si no existe ninguna
     */
    Booking findByRoomIdAndDateRange(Long roomId, LocalDate checkin, LocalDate checkout);
}


