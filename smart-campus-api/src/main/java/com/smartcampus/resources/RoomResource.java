package com.smartcampus.resources;

import com.smartcampus.models.Room;
import com.smartcampus.exceptions.RoomNotEmptyException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.*;

@Path("/rooms")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoomResource {

    public static Map<String, Room> rooms = new HashMap<>();

    // GET all rooms
    @GET
    public Collection<Room> getAllRooms() {
        return rooms.values();
    }

    // POST create room
    @POST
    public Room createRoom(Room room) {
        rooms.put(room.getId(), room);
        return room;
    }

    // GET single room
    @GET
    @Path("/{id}")
    public Room getRoom(@PathParam("id") String id) {
        return rooms.get(id);
    }

    // DELETE room
    @DELETE
    @Path("/{id}")
    public String deleteRoom(@PathParam("id") String id) {

        Room room = rooms.get(id);

        if (room == null) {
            return "Room not found";
        }

        // Check if room has sensors
        if (!room.getSensorIds().isEmpty()) {
            throw new RoomNotEmptyException("Room has active sensors");
        }

        rooms.remove(id);
        return "Room deleted successfully";
    }
}
