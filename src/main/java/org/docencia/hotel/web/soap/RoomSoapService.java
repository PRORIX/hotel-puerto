package org.docencia.hotel.web.soap;

import java.util.Set;

import org.docencia.hotel.domain.entity.Room;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService(
        name = "RoomSoapService",
        targetNamespace = "http://hotel.docencia.org/ws"
)
public interface RoomSoapService {

    @WebMethod(operationName = "GetRoomById")
    @WebResult(name = "room")
    Room getRoomById(@WebParam(name = "id") Long id);

    @WebMethod(operationName = "SaveRoom")
    @WebResult(name = "room")
    Room saveRoom(@WebParam(name = "room") Room room);

    @WebMethod(operationName = "FindAllRooms")
    @WebResult(name = "rooms")
    Set<Room> findAllRooms();

    @WebMethod(operationName = "DeleteRoomById")
    @WebResult(name = "success")
    boolean deleteRoomById(@WebParam(name = "id") Long id);
}

