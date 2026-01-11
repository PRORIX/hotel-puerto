package org.docencia.hotel.web.soap.impl;

import java.util.Set;

import org.docencia.hotel.domain.interfaces.RoomDomain;
import org.docencia.hotel.domain.entity.Room;
import org.docencia.hotel.web.soap.RoomSoapService;
import org.springframework.stereotype.Service;

import jakarta.jws.WebService;

@Service
@WebService(
        endpointInterface = "org.docencia.hotel.web.soap.RoomSoapService",
        targetNamespace = "http://hotel.docencia.org/ws",
        serviceName = "RoomSoapService",
        portName = "RoomSoapPort"
)
public class RoomSoapServiceImpl implements RoomSoapService {

    private final RoomDomain roomDomain;

    public RoomSoapServiceImpl(RoomDomain roomDomain) {
        this.roomDomain = roomDomain;
    }

    @Override
    public Room getRoomById(Long id) {
        return roomDomain.findById(id);
    }

    @Override
    public Room saveRoom(Room room) {
        return roomDomain.save(room);
    }

    @Override
    public Set<Room> findAllRooms() {
        return roomDomain.findAll();
    }

    @Override
    public boolean deleteRoomById(Long id) {
        return roomDomain.deleteById(id);
    }
}

