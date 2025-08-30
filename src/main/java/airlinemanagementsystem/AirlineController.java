package airlinemanagementsystem;

import airlinemanagementsystem.booking.Booking;
import airlinemanagementsystem.flight.Flight;
import airlinemanagementsystem.seat.Seat;
import airlinemanagementsystem.seat.SeatType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/airline")
public class AirlineController {

    private final AirlineManagementSystem system = new AirlineManagementSystem();

    // ------------------ Passengers ------------------

    @PostMapping("/passengers")
    public ResponseEntity<Passenger> addPassenger(@RequestParam String name,
                                                  @RequestParam String email) {
        Passenger passenger = system.addPassenger(name, email);
        return ResponseEntity.ok(passenger);
    }

    // ------------------ Aircraft ------------------

    @PostMapping("/aircrafts")
    public ResponseEntity<Aircraft> addAircraft(@RequestParam String tailNumber,
                                                @RequestParam String model,
                                                @RequestParam int totalSeats) {
        Aircraft aircraft = system.addAircraft(tailNumber, model, totalSeats);
        return ResponseEntity.ok(aircraft);
    }

    // ------------------ Flights ------------------

    @PostMapping("/flights")
    public ResponseEntity<Flight> addFlight(@RequestParam String source,
                                            @RequestParam String destination,
                                            @RequestParam String departure,   // ISO datetime string
                                            @RequestParam String arrival,     // ISO datetime string
                                            @RequestParam String aircraftNumber) {
        LocalDateTime departureTime = LocalDateTime.parse(departure);
        LocalDateTime arrivalTime = LocalDateTime.parse(arrival);

        Flight flight = system.addFlight(source, destination, departureTime, arrivalTime, aircraftNumber);
        return ResponseEntity.ok(flight);
    }

    @GetMapping("/flights/search")
    public ResponseEntity<List<Flight>> searchFlights(@RequestParam String source,
                                                      @RequestParam String destination,
                                                      @RequestParam String date) {
        LocalDate searchDate = LocalDate.parse(date);
        List<Flight> flights = system.searchFlights(source, destination, searchDate);
        return ResponseEntity.ok(flights);
    }

    // ------------------ Bookings ------------------

    @PostMapping("/bookings")
    public ResponseEntity<Booking> bookFlight(@RequestParam String flightNumber,
                                              @RequestParam String passengerId,
                                              @RequestParam String seatNumber,
                                              @RequestParam SeatType seatType,
                                              @RequestParam double price) {
        Seat seat = new Seat(seatNumber, seatType);
        Booking booking = system.bookFlight(flightNumber, passengerId, seat, price);
        return ResponseEntity.ok(booking);
    }

    @DeleteMapping("/bookings/{bookingId}")
    public ResponseEntity<String> cancelBooking(@PathVariable String bookingId) {
        system.cancelBooking(bookingId);
        return ResponseEntity.ok("Booking cancelled: " + bookingId);
    }
}
