package org.docencia.hotel.services.interfaces;

import java.util.Set;

import org.docencia.hotel.domain.entity.Room;
/**
 * @author prorix
 * @version 1.0.0
 * Interfaz con los metodos a realizar
 */
public interface RoomService {
    /**
     * Metodo que comprueba si existe una habitación con el ID especificado.
     * @param id ID de la habitación a buscar
     * @return true si la habitación existe, false en caso contrario
     */
    boolean existsById(Long id);

    /**
     * Metodo que busca y devuelve una habitación por su ID.
     * @param id ID de la habitación a buscar
     * @return la habitación si existe, null en caso contrario
     */
    Room findById(Long id);

    /**
     * Metodo que devuelve un conjunto con todas las habitaciones registradas.
     * @return conjunto de todas las habitaciones
     */
    Set<Room> findAll();

    /**
     * Metodo que guarda una habitación nueva o actualiza una existente.
     * @param room habitación a guardar o actualizar
     * @return la habitación guardada o actualizada
     */
    Room save(Room room);

    /**
     * Metodo que elimina una habitación por su ID.
     * @param id ID de la habitación a eliminar
     * @return true si la eliminación fue exitosa, false en caso contrario
     */
    boolean deleteById(Long id);

    /**
     * Metodo que busca y devuelve una habitación por el ID del hotel al que pertenece.
     * @param hotelId ID del hotel
     * @return la habitación asociada al hotel, null si no existe
     */
    Room findByHotelId(Long hotelId);
}


