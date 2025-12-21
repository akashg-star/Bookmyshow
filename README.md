# BookMyShow Clone 🎬

A backend-focused BookMyShow clone built using Spring Boot that allows users to browse movies, view show timings, book seats, and manage bookings.

This project focuses on clean REST API design, database relationships, and real-world backend workflows.

---

## 🛠 Tech Stack

- Language: Java
- Backend Framework: Spring Boot
- Database: MySQL
- ORM: Hibernate / JPA
- API Style: RESTful APIs
- Build Tool: Maven
- Tools: Git, Postman

---

## ✨ Features

### User Features
- User registration and login
- Browse movies by city
- View theatres and show timings
- Select seats and book tickets
- View booking history

### Admin Features
- Add / update movies
- Add theatres and shows
- Manage seat availability
- View all bookings

---

## 🧠 System Design & Architecture

- Layered architecture (Controller → Service → Repository)
- REST APIs handle all client requests
- Service layer contains business logic
- Repository layer manages database operations
- Proper entity relationships using JPA annotations

---

## 🗄 Database Design

- User
- Movie
- Theatre
- Show
- Seat
- Booking

Relationships:
- One movie can have multiple shows
- One show belongs to one theatre
- One booking can have multiple seats

---

## 🚀 How to Run the Project Locally

1. Clone the repository  
