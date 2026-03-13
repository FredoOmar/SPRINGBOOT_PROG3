package com.Spring_Hotel.Booking.controller;

import com.Spring_Hotel.Booking.Model.Booking;
import com.Spring_Hotel.Booking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
@Tag(name = "Booking", description = "Hotel room booking management API")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @GetMapping
    @Operation(summary = "Get all bookings", description = "Returns the list of all bookings stored in memory")
    @ApiResponse(responseCode = "200", description = "List of bookings returned successfully")
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }


    @PostMapping
    @Operation(summary = "Create a booking", description = "Creates a new booking. Room numbers must be between 1 and 9. Returns the full list of bookings.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Booking created successfully, returns updated list"),
            @ApiResponse(responseCode = "409", description = "Room already booked on the given date"),
            @ApiResponse(responseCode = "422", description = "Validation error: room number out of range or missing required fields")
    })
    public ResponseEntity<List<Booking>> createBooking(@Valid @RequestBody Booking booking) {
        List<Booking> updatedList = bookingService.createBooking(booking);
        return ResponseEntity.ok(updatedList);
    }
}