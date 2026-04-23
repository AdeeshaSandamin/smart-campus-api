# Smart Campus API

## 📌 Project Overview

The Smart Campus API is a RESTful web service developed using Java and JAX-RS. It simulates a smart campus environment by managing rooms, sensors, and sensor readings.

The system allows:

* Managing rooms
* Registering sensors to rooms
* Recording sensor readings
* Monitoring environmental data such as temperature and humidity

---

## 🏗️ Technologies Used

* Java (JDK 8)
* JAX-RS (Jersey)
* Apache Tomcat
* Maven
* Postman (for testing)

---

## 📂 Project Structure

```
com.smartcampus.api
│
├── Models
│   ├── Room.java
│   ├── Sensor.java
│   ├── SensorReading.java
│
├── Resources
│   ├── RoomResource.java
│   ├── SensorResource.java
│   ├── SensorReadingResource.java
│   ├── DiscoveryResource.java
│
├── Exceptions
│   ├── RoomNotEmptyException.java
│   ├── LinkedResourceNotFoundException.java
│   ├── SensorUnavailableException.java
│
├── Mappers
│   ├── RoomNotEmptyExceptionMapper.java
│   ├── LinkedResourceNotFoundExceptionMapper.java
│   ├── SensorUnavailableExceptionMapper.java
│   ├── GlobalExceptionMapper.java
│
├── Filters
│   ├── LoggingFilter.java
│
├── Config
│   ├── ApplicationConfig.java
│
├── Data
│   ├── DataStore.java
```

---

## 🚀 How to Run the Project

1. Open project in NetBeans
2. Ensure Apache Tomcat is configured
3. Right-click project → Run
4. Open browser:

```
http://localhost:8080/mavenproject1/api/v1
```

---

## 🔗 API Base URL

```
http://localhost:8080/mavenproject1/api/v1
```

---

## 📡 API Endpoints

### 🔹 Rooms

| Method | Endpoint    | Description    |
| ------ | ----------- | -------------- |
| GET    | /rooms      | Get all rooms  |
| POST   | /rooms      | Create room    |
| GET    | /rooms/{id} | Get room by ID |
| DELETE | /rooms/{id} | Delete room    |

---

### 🔹 Sensors

| Method | Endpoint                  | Description     |
| ------ | ------------------------- | --------------- |
| GET    | /sensors                  | Get all sensors |
| GET    | /sensors?type=Temperature | Filter sensors  |
| POST   | /sensors                  | Add sensor      |
| GET    | /sensors/room/{id}        | Sensors by room |
| DELETE | /sensors/{id}             | Delete sensor   |

---

### 🔹 Sensor Readings

| Method | Endpoint              | Description            |
| ------ | --------------------- | ---------------------- |
| GET    | /readings             | Get all readings       |
| POST   | /readings             | Add reading            |
| GET    | /readings/sensor/{id} | Get readings by sensor |
| DELETE | /readings/{id}        | Delete reading         |

---

### 🔹 Sub-Resource

| Method | Endpoint               | Description         |
| ------ | ---------------------- | ------------------- |
| GET    | /sensors/{id}/readings | Get sensor readings |
| POST   | /sensors/{id}/readings | Add reading         |

---

### 🔹 Discovery Endpoint

| Method | Endpoint |              |
| ------ | -------- | ------------ |
| GET    | /        | API metadata |

---

## ⚠️ Error Handling

| Code | Description           |
| ---- | --------------------- |
| 409  | Room has sensors      |
| 422  | Invalid roomId        |
| 403  | Sensor in maintenance |
| 500  | Internal server error |

---

## 🧪 Testing

The API was tested using Postman with:

* Valid requests
* Invalid inputs
* Edge cases
* Error handling scenarios

---

## 🔐 Features Implemented

* RESTful API design
* Versioning (`/api/v1`)
* Validation
* Filtering (`?type`)
* Sub-resource handling
* Exception handling (409, 422, 403, 500)
* Logging using filters

---

# 📘 Conceptual Answers

---

## Part 1: Service Architecture & Setup

### 1. JAX-RS Resource Lifecycle

In JAX-RS, resource classes follow a per-request lifecycle...

### 2. Hypermedia (HATEOAS)

Hypermedia as the Engine of Application State...

---

## Part 2: Room Management

### 1. IDs vs Full Objects

Returning only IDs reduces bandwidth...

### 2. DELETE Idempotency

DELETE is idempotent because...

---

## Part 3: Sensor Operations

### 1. @Consumes Behavior

The API only accepts JSON...

### 2. QueryParam vs PathParam

Query parameters are better...

---

## Part 4: Sub-Resource Pattern

The Sub-Resource Locator pattern improves modularity...

---

## Part 5: Error Handling

### 1. 422 vs 404

422 is more accurate...

### 2. Stack Trace Risks

Stack traces expose internal details...

### 3. Logging Filters

Filters centralize logging...

---

