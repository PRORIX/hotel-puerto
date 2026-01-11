package org.docencia.hotel.mapper.jpa;

import java.util.Set;

import org.docencia.hotel.domain.entity.Hotel;
import org.docencia.hotel.persistence.jpa.HotelEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface HotelMapper {

    @Mapping(target = "rooms", ignore= true)
    HotelEntity toEntity(Hotel domain);
    
    Hotel toDomain(HotelEntity entity);

    Set<Hotel> toDomain(Set<HotelEntity> bookings);

    Set<HotelEntity> toEntity(Set<Hotel> bookings);
}

