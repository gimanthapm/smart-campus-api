# Smart Campus API

## Overview

This project is a RESTful API for managing smart campus resources including rooms, sensors, and sensor readings. It is implemented using Java, JAX-RS (Jersey), and Grizzly HTTP server.

---

## Features

* Room management (create, retrieve, delete)
* Sensor management with validation
* Nested sensor readings
* Filtering using query parameters
* Proper HTTP status codes and exception handling
* Logging using JAX-RS filters

---

## API Endpoints

### Discovery

GET /api/v1

---

### Rooms

* GET /api/v1/rooms
* POST /api/v1/rooms
* GET /api/v1/rooms/{id}
* DELETE /api/v1/rooms/{id}

---

### Sensors

* GET /api/v1/sensors
* GET /api/v1/sensors?type=Temperature
* POST /api/v1/sensors

---

### Sensor Readings

* GET /api/v1/sensors/{id}/readings
* POST /api/v1/sensors/{id}/readings

---

## Design Decisions

### Why Query Parameters?

Query parameters are used for filtering because they provide flexibility and scalability without modifying endpoint structure.

### Why Sub-Resource Locator?

Sub-resource locators help organize nested resources, improve modularity, and align with RESTful design.

### Why 422 Instead of 404?

422 is used when the request is valid but contains incorrect data (e.g., referencing a non-existent room).

### Why Hide Stack Traces?

To prevent exposing internal implementation details and improve API security.

### Why Logging Filters?

Logging filters centralize request/response logging and avoid duplication in resource classes.

---

## How to Run

1. Clone repository
2. Run Main.java
3. Use Postman to test endpoints

---

## Example Requests

### Create Room

POST /rooms

{
"id": "LIB-301",
"name": "Library Room",
"capacity": 50
}

### Create Sensor

POST /sensors

{
"id": "TEMP-001",
"type": "Temperature",
"status": "ACTIVE",
"currentValue": 25,
"roomId": "LIB-301"
}

### Add Reading

POST /sensors/TEMP-001/readings

{
"id": "r1",
"timestamp": 1713000000000,
"value": 27.5
}
