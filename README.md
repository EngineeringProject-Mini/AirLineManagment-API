# Elevator Control System API

This is a simple implemention of an Airline Management System that allows users to book flights, manage passengers, handle seat assignments, process payments, and track bookings and flights.

---

## 🚀 Getting Started

### 1. Generate Project with Spring Initializr
1. Go to [Spring Initializr](https://start.spring.io/).
2. Fill in the details:
   - Project: Maven
   - Language: Java
   - Spring Boot Version: (latest stable, e.g., 3.x.x)
   - Group: elevatorsystem
   - Artifact: 
   - Name: elevatorsystem
   - Packaging: Jar
   - Java: 17 (or your installed version)
3. Add dependencies:
   - Spring Web
   - - Lombok
4. Click Generate, and extract the downloaded project.

---

### 2. Open in IntelliJ IDEA
1. Open IntelliJ IDEA.
2. Import the project by selecting the extracted folder.
3. Wait until Maven builds the project and dependencies are downloaded.

---

### 3. Run the Application
1. Locate the main class:  
   src/main/java/elevaorsystem.java
2. Right-click and select Run 'ElevarorststemApplication'.
3. The application will start on http://localhost:8080 by default.

---

### 4. Testing the APIs
You can use Postman or curl to test the APIs.  
For example:
- External Request:  
  POST http://localhost:8080/elevators/request?floor=5&direction=UP
- Internal Request (Cabin Call):
  POST http://localhost:8080/elevators/1/select?floor=10
- Shutdown system:  
  POST http://localhost:8080/elevators/shutdown

---

## 🛠️ Tech Stack
- Java 17+
- Spring Boot
- Maven
- REST API

Perfect 🚀
Here’s a clean list of **Airline Management System REST APIs** from your `AirlineController` with brief descriptions:

---

## ✈ Airline Management System – API Endpoints

### 👤 Passenger Management

#### 1. **Add Passenger**

**POST** `/airline/passengers`

* **Params**:

  * `name` (String) → Passenger name
  * `email` (String) → Passenger email
* **Description**: Registers a new passenger in the system.
* **Response**: Passenger details (JSON).
<img width="1366" height="768" alt="Screenshot (387)" src="https://github.com/user-attachments/assets/d3031bd1-df6a-48fa-aa07-2bef14d7fbcf" />

---

### 🛩 Aircraft Management

#### 2. **Add Aircraft**

**POST** `/airline/aircrafts`

* **Params**:

  * `tailNumber` (String) → Unique aircraft identifier
  * `model` (String) → Aircraft model (e.g., Boeing 737)
  * `totalSeats` (int) → Total number of seats available
* **Description**: Adds a new aircraft to the system.
* **Response**: Aircraft details (JSON).
<img width="1366" height="768" alt="Screenshot (388)" src="https://github.com/user-attachments/assets/c0e435e4-f597-4915-86e9-80345b792731" />

---

### 🛫 Flight Management

#### 3. **Add Flight**

**POST** `/airline/flights`

* **Params**:

  * `source` (String) → Departure location
  * `destination` (String) → Arrival location
  * `departure` (String, ISO datetime) → e.g., `2025-08-28T10:00:00`
  * `arrival` (String, ISO datetime) → e.g., `2025-08-28T14:00:00`
  * `aircraftNumber` (String) → Assigned aircraft tail number
* **Description**: Creates a new flight with schedule and aircraft.
* **Response**: Flight details (JSON).

#### 4. **Search Flights**

**GET** `/airline/flights/search`

* **Params**:

  * `source` (String) → Departure location
  * `destination` (String) → Arrival location
  * `date` (String, ISO date) → e.g., `2025-08-28`
* **Description**: Searches flights by source, destination, and date.
* **Response**: List of available flights (JSON).
<img width="1366" height="768" alt="Screenshot (389)" src="https://github.com/user-attachments/assets/1c2c0684-d571-452e-a27e-3589a9677c4f" />

---

### 🎟 Booking Management

#### 5. **Book Flight**

**POST** `/airline/bookings`

* **Params**:

  * `flightNumber` (String) → Flight ID/number
  * `passengerId` (String) → Passenger ID
  * `seatNumber` (String) → Desired seat number (e.g., 12A)
  * `seatType` (Enum: ECONOMY, BUSINESS, FIRST) → Seat class
  * `price` (double) → Ticket price
* **Description**: Books a seat for a passenger on a specific flight.
* **Response**: Booking details (JSON).

#### 6. **Cancel Booking**

**DELETE** `/airline/bookings/{bookingId}`

* **Path Variable**:

  * `bookingId` (String) → Unique booking ID
* **Description**: Cancels an existing booking.
* **Response**: Confirmation message.
* <img width="1366" height="768" alt="Screenshot (390)" src="https://github.com/user-attachments/assets/18001f05-ec92-466d-a181-131f65079343" />


---


