# Doctor Appointment Booking API

A backend system for managing doctor appointments built with **Spring Boot**, **PostgreSQL**, and **JWT Authentication**.

The project demonstrates a real-world booking system architecture including authentication, appointment scheduling, and slot availability calculation.

---

## Features

* JWT Authentication
* Doctor profile management
* Appointment booking system
* Available slots calculation
* Double booking protection
* Global exception handling
* Pagination support
* REST API design
* Swagger API documentation

---

## Tech Stack

Backend

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA

Database

* PostgreSQL

Infrastructure

* Docker

---

## Architecture

Client
↓
Controller
↓
Service
↓
Repository
↓
PostgreSQL

---

## API Endpoints

### Authentication

POST /auth/register
POST /auth/login

### Doctors

GET /doctors
POST /doctors
GET /doctors/{id}

### Appointment

POST /appointments
GET /appointments/patient/{id}
GET /appointments/doctor/{id}

### Available Slots

GET /doctors/{id}/available-slots?date=YYYY-MM-DD

---

## Running the Project

Clone the repository

git clone https://github.com/YOUR_USERNAME/doctor-booking-api

Start database

docker compose up -d

Run application

./mvnw spring-boot:run

---

## Example Request

POST /appointments

{
"doctorId": 1,
"appointmentTime": "2026-03-10T15:00:00"
}

---

             Client
                |
                v
           Controller
                |
                v
             Service
                |
                v
           Repository
                |
                v
           PostgreSQL


Api example

POST /appointments

{
"doctorId": 1,
"appointmentTime": "2026-03-10T15:00:00"
}

Response
{
"id": 3,
"doctorId": 1,
"patientId": 1,
"appointmentTime": "2026-03-10T15:00:00",
"status": "BOOKED"
}

## Author

Vugar
