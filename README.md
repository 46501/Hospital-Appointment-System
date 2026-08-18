# Hospital Appointment Management System (DSA Course Project)

A complete, clean, beginner-friendly Hospital Appointment Management System built as a college/course project. This project demonstrates **Data Structures & Algorithms** through a practical hospital appointment workflow using Java, Spring Boot, and MySQL.

## Features

- **Patient Management:** CRUD operations for patients with emergency flags.
- **Doctor Management:** CRUD operations for doctors, tracking specialization, experience, and fees.
- **Appointment System:** Book, view, complete, or cancel appointments.
- **DSA Demonstrations:** Visual and backend implementations of Queues, Stacks, Priority Queues, HashMaps, and Graphs.
- **Clean Dashboard:** Overview of current system state (patients waiting, emergency patients, etc.).

## Tech Stack

- **Backend:** Java 17, Spring Boot, Spring Data JPA, Validation.
- **Database:** MySQL.
- **Frontend:** Vanilla HTML, CSS, JavaScript (Fetch API).

## DSA Concepts Used

| DSA | Usage | Complexity |
| --- | --- | --- |
| **Priority Queue** | Managing Emergency patients (`Critical` -> `Emergency` -> `High` -> `Normal`). | O(log n) |
| **Queue (FIFO)** | Normal patients waiting list. | O(1) enqueue/dequeue |
| **HashMap** | Patient lookup/cache for fast retrieval by ID. | O(1) average |
| **Stack (LIFO)** | Appointment history (tracking cancelled or completed appointments). | O(1) push/pop |
| **Sorting** | Sorting doctors by fee or experience, and appointments by priority or date. | O(n log n) |
| **Graph (BFS)** | Finding the shortest path between hospital departments. | O(V + E) |

### Why Each DSA was Used
- **Priority Queue:** In real-world hospitals, emergency patients must preempt normal patients, making `PriorityQueue` the perfect data structure.
- **Queue:** Regular checkups are naturally handled on a first-come, first-served basis.
- **HashMap:** Lookups for patient records by ID are frequent; HashMap ensures fast response times.
- **Stack:** Tracking history where the most recent event is most relevant (like an "undo" or recent logs) perfectly maps to Stack behavior.
- **Sorting (TimSort):** Users often want to filter/order doctors by years of experience or consultation fee.
- **Graph (BFS):** Hospital floorplans are complex; finding the shortest path between departments minimizes patient walking distance.

## System Architecture

Layered architecture keeping concerns separated:
- `controller/`: REST API endpoints.
- `service/`: Business logic.
- `repository/`: Spring Data JPA interfaces for MySQL access.
- `entity/`: Database schema mapping.
- `dto/`: Data Transfer Objects.
- `dsa/`: Custom data structures wrapping Java collections.
- `exception/`: Global `@ControllerAdvice` error handling.

## Database Design

- `patients` (1 to Many) `appointments`
- `doctors` (1 to Many) `appointments`

## API Endpoints

### Patients
- `GET /api/patients` - Get all patients
- `GET /api/patients/{id}` - Get patient by ID
- `POST /api/patients` - Create patient
- `PUT /api/patients/{id}` - Update patient
- `DELETE /api/patients/{id}` - Delete patient

### Doctors
- `GET /api/doctors` - Get all doctors
- `GET /api/doctors/{id}` - Get doctor by ID
- `POST /api/doctors` - Create doctor
- `PUT /api/doctors/{id}` - Update doctor
- `DELETE /api/doctors/{id}` - Delete doctor

### Appointments
- `GET /api/appointments` - Get all appointments
- `GET /api/appointments/{id}` - Get appointment by ID
- `POST /api/appointments` - Book appointment
- `PUT /api/appointments/{id}/status` - Update status (WAITING, CONFIRMED, COMPLETED, CANCELLED)
- `DELETE /api/appointments/{id}` - Delete appointment

### DSA Specific Endpoints
- `GET /api/dsa/emergency-queue` - Get Priority Queue elements
- `GET /api/dsa/normal-queue` - Get FIFO Queue elements
- `GET /api/dsa/cancelled-history` - Get Stack elements
- `GET /api/dsa/next-patient` - Get next patient (Checks PQ, then normal queue)
- `GET /api/dsa/doctors/sorted` - Sort doctors by `experience` or `fee`
- `GET /api/dsa/appointments/sorted` - Sort appointments by `priority` or `date`
- `GET /api/dsa/graph/shortest-path` - BFS Shortest path between departments

## How to Run the Project

1. **MySQL Setup:**
   - Create a database in MySQL: `CREATE DATABASE hospital_db;`
   - Update `src/main/resources/application.properties` with your MySQL `username` and `password` if they differ from the default (`root` / empty).

2. **Backend & Frontend Run Command:**
   - Open terminal in the project root directory.
   - Run using Maven:
     ```bash
     mvn spring-boot:run
     ```
   - The embedded Tomcat server will start on port `8080`.
   - The frontend is served statically by Spring Boot. Open your browser and navigate to:
     `http://localhost:8080/`

## Viva Questions and Answers

**Q1: Why did you use a Priority Queue instead of a normal Queue for emergencies?**
*A1:* A normal Queue follows FIFO (First-In-First-Out), meaning a critical patient arriving later would have to wait for normal patients. A Priority Queue automatically sorts elements based on a predefined priority, ensuring critical emergencies are processed first regardless of arrival time.

**Q2: How does the HashMap provide O(1) average lookup time?**
*A2:* HashMap uses a hashing function to compute an index based on the key (Patient ID). This index points directly to the memory location where the value (Patient object) is stored, avoiding the need to traverse the dataset.

**Q3: Explain Breadth-First Search (BFS) in the context of your graph.**
*A3:* BFS explores the hospital department graph layer by layer, starting from the source department. It checks all immediate neighbors first before moving deeper, which guarantees that the first time it reaches the destination department, it has found the shortest path (fewest edges).

**Q4: Why use layered architecture (Controller, Service, Repository)?**
*A4:* It separates concerns. Controllers handle HTTP requests, Services contain business/DSA logic, and Repositories handle database operations. This makes the code cleaner, easier to maintain, and easier to test.

## Future Improvements

- Add JWT-based Authentication for Admin/Doctor/Patient roles.
- Dockerize the application for easier deployment.
- Integrate a real notification system (Email/SMS) for appointment confirmations.
