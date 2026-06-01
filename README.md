# Alumni Management System - Backend

## Project Overview

The Alumni Management System Backend is a Spring Boot REST API application designed to manage alumni, students, events, jobs, mentorship programs, donations, and user authentication.

The backend handles all business logic, data processing, and database operations while exposing RESTful APIs for the frontend application.

---

## Features

### User Management
- User Registration
- User Login
- Role Management

### Alumni Management
- Add Alumni Details
- View Alumni Profiles
- Update Alumni Information
- Delete Alumni Records

### Student Management
- Student Registration
- Profile Management

### Event Management
- Create Events
- View Events
- Manage Event Participation

### Job Portal
- Post Job Opportunities
- View Available Jobs

### Mentorship Program
- Create Mentorship Events
- Manage Mentor-Mentee Participation

### Donation Management
- Track Alumni Donations
- View Donation Records

---

## Technologies Used

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven

---

## Project Structure

```text
src
 └── main
      └── java
           └── com.kit.ams
                ├── config
                ├── controller
                │    ├── AlumniController
                │    ├── DonationController
                │    ├── EventController
                │    ├── JobController
                │    ├── MentorshipEventController
                │    ├── StudentController
                │    └── UserController
                │
                ├── dto
                │    ├── AlumniDto
                │    └── EventParticipationRequest
                │
                ├── model
                │    ├── Alumni
                │    ├── Donation
                │    ├── Event
                │    ├── EventParticipation
                │    ├── Job
                │    ├── MentorshipEvent
                │    ├── Role
                │    ├── Student
                │    └── User
                │
                └── repository
```

---

## Database Configuration

Update your database settings inside:

```properties
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/alumni_db
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## Installation

### Clone Repository

```bash
git clone <repository-url>
```

### Navigate to Project

```bash
cd AMS
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

Or run the main Spring Boot application directly from your IDE.

---

## API Modules

| Module | Description |
|----------|-------------|
| User | User registration and login |
| Alumni | Alumni profile management |
| Student | Student profile management |
| Event | Event creation and participation |
| Job | Job posting and viewing |
| Mentorship | Mentorship event management |
| Donation | Donation tracking |

---

## REST API Endpoints

### Alumni

```http
GET    /alumni
POST   /alumni
PUT    /alumni/{id}
DELETE /alumni/{id}
```

### Students

```http
GET    /students
POST   /students
PUT    /students/{id}
DELETE /students/{id}
```

### Events

```http
GET    /events
POST   /events
PUT    /events/{id}
DELETE /events/{id}
```

### Jobs

```http
GET    /jobs
POST   /jobs
```

### Donations

```http
GET    /donations
POST   /donations
```

---

## Running Tests

```bash
mvn test
```

---

## Future Enhancements

- JWT Authentication
- Email Notifications
- Alumni Networking Features
- Dashboard Analytics
- Event Registration System
- Job Application Tracking

---

## Author

Developed as part of the Alumni Management System project using Spring Boot and MySQL.