package com.smartcampus.api;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/rooms")
public class RoomResource {

    // ✅ GET all rooms
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Room> getAllRooms() {
        return DataStore.rooms;
    }

    // ✅ POST add new room (WITH VALIDATION 🔥)
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public String addRoom(Room room) {

        // ❌ Null check
        if (room == null) {
            return "Invalid room data";
        }

        // ❌ Name validation
        if (room.getName() == null || room.getName().trim().isEmpty()) {
            return "Room name is required";
        }

        // ❌ Capacity validation
        if (room.getCapacity() <= 0) {
            return "Capacity must be greater than 0";
        }

        // ✅ Add room
        DataStore.rooms.add(room);

        return "Room added successfully";
    }

    // ✅ GET room by ID
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Room getRoomById(@PathParam("id") int id) {

        for (Room r : DataStore.rooms) {
            if (r.getId() == id) {
                return r;
            }
        }

        throw new NotFoundException("Room not found");
    }

    // ✅ DELETE room (WITH CUSTOM EXCEPTION 🔥🔥)
    @DELETE
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public String deleteRoom(@PathParam("id") int id) {

        Room roomToDelete = null;

        // 🔍 Find room
        for (Room r : DataStore.rooms) {
            if (r.getId() == id) {
                roomToDelete = r;
                break;
            }
        }

        // ❌ Not found → proper exception (better than String)
        if (roomToDelete == null) {
            throw new NotFoundException("Room not found");
        }

        // ❗ Business rule → CUSTOM EXCEPTION (HIGH MARK 🔥)
        if (!roomToDelete.getSensors().isEmpty()) {
            throw new RoomNotEmptyException("Room has active sensors. Cannot delete.");
        }

        // 🗑️ Delete safely
        DataStore.rooms.remove(roomToDelete);

        return "Room deleted successfully";
    }
}