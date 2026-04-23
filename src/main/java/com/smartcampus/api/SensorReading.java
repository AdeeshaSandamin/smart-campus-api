package com.smartcampus.api;

public class SensorReading {

    private int id;
    private String timestamp;
    private double value;
    private int sensorId;   // ✅ IMPORTANT (fix)

    // Default constructor
    public SensorReading() {}

    // Full constructor
    public SensorReading(int id, String timestamp, double value, int sensorId) {
        this.id = id;
        this.timestamp = timestamp;
        this.value = value;
        this.sensorId = sensorId;
    }

    // Getter & Setter - id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter & Setter - timestamp
    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    // Getter & Setter - value
    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    // ✅ Getter & Setter - sensorId (VERY IMPORTANT)
    public int getSensorId() {
        return sensorId;
    }

    public void setSensorId(int sensorId) {
        this.sensorId = sensorId;
    }
}