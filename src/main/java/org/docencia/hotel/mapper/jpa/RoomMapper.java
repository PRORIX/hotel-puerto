package org.docencia.hotel.mapper.jpa;

import java.util.Set;

import org.docencia.hotel.domain.entity.Room;
import org.docencia.hotel.persistence.jpa.RoomEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoomMapper {

    @Mapping(target = "bookings", ignore = true)
    RoomEntity toEntity(Room domain);

    Room toDomain(RoomEntity entity);

    Set<Room> toDomain(Set<RoomEntity> bookings);

    Set<RoomEntity> toEntity(Set<Room> bookings);
}

