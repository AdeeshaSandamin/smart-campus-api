package com.smartcampus.api;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/readings")
public class SensorReadingResource {

    // ✅ GET all readings
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<SensorReading> getAllReadings() {
        return DataStore.readings;
    }

    // ✅ POST add reading (WITH VALIDATION 🔥)
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public String addReading(SensorReading reading) {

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

        // ❌ Sensor ID validation
        if (reading.getSensorId() <= 0) {
            return "Invalid sensor ID";
        }

        // 🔍 Find sensor
        Sensor sensor = null;

        for (Sensor s : DataStore.sensors) {
            if (s.getId() == reading.getSensorId()) {
                sensor = s;
                break;
            }
        }

        // ❌ Sensor not found
        if (sensor == null) {
            return "Sensor not found";
        }
        // ❗ Check sensor status
        if ("MAINTENANCE".equalsIgnoreCase(sensor.getStatus())) {
            throw new SensorUnavailableException(
                    "Sensor is under maintenance. Cannot accept readings."
            );        
        }

        // ➕ Add reading
        DataStore.readings.add(reading);
        sensor.getReadings().add(reading);

        // 🔄 Update sensor current value
        sensor.setCurrentValue(reading.getValue());

        return "Reading added successfully";
    }

    // ✅ GET readings by sensor
    @GET
    @Path("/sensor/{sensorId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<SensorReading> getBySensor(@PathParam("sensorId") int sensorId) {

        for (Sensor s : DataStore.sensors) {
            if (s.getId() == sensorId) {
                return s.getReadings();
            }
        }

        throw new NotFoundException("Sensor not found");
    }

    // ✅ DELETE reading (SAFE REMOVE 🔥)
    @DELETE
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public String deleteReading(@PathParam("id") int id) {

        SensorReading readingToDelete = null;

        // 🔍 Find reading
        for (SensorReading r : DataStore.readings) {
            if (r.getId() == id) {
                readingToDelete = r;
                break;
            }
        }

        // ❌ Not found
        if (readingToDelete == null) {
            return "Reading not found";
        }

        // 🔗 Remove from sensor
        for (Sensor s : DataStore.sensors) {
            s.getReadings().remove(readingToDelete);
        }

        // 🗑️ Remove from global list
        DataStore.readings.remove(readingToDelete);

        return "Reading deleted successfully";
    }
}