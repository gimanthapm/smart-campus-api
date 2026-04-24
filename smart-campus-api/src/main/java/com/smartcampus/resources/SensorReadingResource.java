package com.smartcampus.resources;

import com.smartcampus.models.Sensor;
import com.smartcampus.models.SensorReading;
import com.smartcampus.exceptions.SensorUnavailableException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.*;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorReadingResource {

    private String sensorId;

    // storage: sensorId → list of readings
    private static Map<String, List<SensorReading>> readingsMap = new HashMap<>();

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    // GET readings
    @GET
    public List<SensorReading> getReadings() {
        return readingsMap.getOrDefault(sensorId, new ArrayList<>());
    }

    // POST reading
    @POST
    public SensorReading addReading(SensorReading reading) {

        readingsMap.putIfAbsent(sensorId, new ArrayList<>());
        readingsMap.get(sensorId).add(reading);

        // Update parent sensor value
        Sensor sensor = SensorResource.sensors.get(sensorId);
        if (sensor != null) {
            sensor.setCurrentValue(reading.getValue());
        }

        // Sensor maintenance
        if (sensor != null && sensor.getStatus().equals("MAINTENANCE")) {
            throw new SensorUnavailableException("Sensor is under maintenance");
        }

        return reading;
    }
}