package com.Spring_Hotel.Booking.service;

import com.Spring_Hotel.Booking.Model.Booking;
import com.Spring_Hotel.Booking.exception.RoomAlreadyBookedException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {


    private final List<Booking> bookings = new ArrayList<>();


    public List<Booking> getAllBookings() {
        return bookings;
    }


    public List<Booking> createBooking(Booking booking) {
        boolean roomAlreadyBooked = bookings.stream()
                .anyMatch(b -> b.getRoomNumber().equals(booking.getRoomNumber())
                        && b.getBookingDate().equals(booking.getBookingDate()));

        if (roomAlreadyBooked) {
            throw new RoomAlreadyBookedException(
                    "Room " + booking.getRoomNumber() + " is already booked on " + booking.getBookingDate()
            );
        }

        bookings.add(booking);
        return bookings;
    }
}