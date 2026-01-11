package org.docencia.hotel.services.interfaces;

import java.util.Set;

import org.docencia.hotel.domain.entity.Hotel;
/**
 * @author prorix
 * @version 1.0.0
 * Interfaz con los metodos a realizar
 */
public interface HotelService {
        /**
     * Metodo que comprueba si existe un hotel con el ID especificado.
     * @param id ID del hotel a buscar
     * @return true si el hotel existe, false en caso contrario
     */
    boolean existsById(Long id);

    /**
     * Metodo que busca y devuelve un hotel por su ID.
     * @param id ID del hotel a buscar
     * @return el hotel si existe, null en caso contrario
     */
    Hotel findById(Long id);

    /**
     * Metodo que devuelve un conjunto con todos los hoteles registrados.
     * @return conjunto de todos los hoteles
     */
    Set<Hotel> findAll();

    /**
     * Metodo que guarda un hotel nuevo o actualiza uno existente.
     * @param hotel hotel a guardar o actualizar
     * @return el hotel guardado o actualizado
     */
    Hotel save(Hotel hotel);

    /**
     * Metodo que elimina un hotel por su ID.
     * @param id ID del hotel a eliminar
     * @return true si la eliminación fue exitosa, false en caso contrario
     */
    boolean deleteById(Long id);
}


