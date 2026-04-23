package com.smartcampus.api;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;
import java.util.ArrayList;

@Path("/sensors")
public class SensorResource {

    // ✅ GET all sensors (WITH FILTER 🔥)
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Sensor> getAllSensors(@QueryParam("type") String type) {

        // No filter → return all
        if (type == null || type.trim().isEmpty()) {
            return DataStore.sensors;
        }

        // Filter by type
        List<Sensor> filtered = new ArrayList<>();

        for (Sensor s : DataStore.sensors) {
            if (s.getType() != null &&
                s.getType().equalsIgnoreCase(type)) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    // ✅ POST add sensor (WITH VALIDATION 🔥)
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public String addSensor(Sensor sensor) {

        // ❌ Null check
        if (sensor == null) {
            return "Invalid sensor data";
        }

        // ❌ Type validation
        if (sensor.getType() == null || sensor.getType().trim().isEmpty()) {
            return "Sensor type is required";
        }

        // ❌ Status validation
        if (sensor.getStatus() == null || sensor.getStatus().trim().isEmpty()) {
            return "Sensor status is required";
        }

        // ❌ Room ID validation
        if (sensor.getRoomId() <= 0) {
            return "Invalid room ID";
        }

        // 🔍 Check room exists
        Room room = null;

        for (Room r : DataStore.rooms) {
            if (r.getId() == sensor.getRoomId()) {
                room = r;
                break;
            }
        }

        if (room == null) {
            throw new LinkedResourceNotFoundException(
                    "Invalid roomId. Room does not exist."
            );        
            
        }

        // ✅ Add sensor
        DataStore.sensors.add(sensor);
        room.getSensors().add(sensor);

        return "Sensor added successfully";
    }

    // ✅ GET sensors by room ID
    @GET
    @Path("/room/{roomId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Sensor> getSensorsByRoom(@PathParam("roomId") int roomId) {

        for (Room r : DataStore.rooms) {
            if (r.getId() == roomId) {
                return r.getSensors();
            }
        }

        throw new NotFoundException("Room not found");
    }

    // ✅ DELETE sensor (WITH BUSINESS RULE 🔥)
    @DELETE
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public String deleteSensor(@PathParam("id") int id) {

        Sensor sensorToDelete = null;

        // 🔍 Find sensor
        for (Sensor s : DataStore.sensors) {
            if (s.getId() == id) {
                sensorToDelete = s;
                break;
            }
        }

        // ❌ Not found
        if (sensorToDelete == null) {
            return "Sensor not found";
        }

        // ❗ Rule: cannot delete if readings exist
        if (!sensorToDelete.getReadings().isEmpty()) {
            return "Cannot delete sensor. Readings exist.";
        }

        // 🔗 Remove from room
        for (Room r : DataStore.rooms) {
            r.getSensors().remove(sensorToDelete);
        }

        // 🗑️ Remove globally
        DataStore.sensors.remove(sensorToDelete);

        return "Sensor deleted successfully";
    }

    // =====================================================
    // 🔥 SUB-RESOURCE (HIGH MARK PART) 🔥
    // =====================================================

    // ✅ GET readings of a specific sensor
    @GET
    @Path("/{id}/readings")
    @Produces(MediaType.APPLICATION_JSON)
    public List<SensorReading> getReadingsBySensor(@PathParam("id") int id) {

        for (Sensor s : DataStore.sensors) {
            // ❗ Check maintenance state
            if ("MAINTENANCE".equalsIgnoreCase(s.getStatus())) {
                throw new SensorUnavailableException(
                        "Sensor is under maintenance. Cannot accept readings."
                );
        
            }
            if (s.getId() == id) {
                return s.getReadings();
            }
        }

        throw new NotFoundException("Sensor not found");
    }

    // ✅ POST reading to a specific sensor (WITH VALIDATION ?)
    @POST
    @Path("/{id}/readings")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public String addReadingToSensor(@PathParam("id") int id, SensorReading reading) {

        // ❌ Null check
        if (reading == null) {
            return "Invalid reading data";
        }

        // ❌ Value validation
        if (reading.getValue() <= 0) {
            return "Reading value must be greater than 0";
        }

        // ❌ Timestamp validation
        if (reading.getTimestamp() == null || reading.getTimestamp().trim().isEmpty()) {
            return "Timestamp is required";
        }

        for (Sensor s : DataStore.sensors) {
            if (s.getId() == id) {

                // 🔗 Link reading to sensor
                reading.setSensorId(id);

                // ✅ Save reading
                DataStore.readings.add(reading);
                s.getReadings().add(reading);

                // 🔄 Update current value
                s.setCurrentValue(reading.getValue());

                return "Reading added to sensor successfully";
            }
        }

        return "Sensor not found";
    }
}