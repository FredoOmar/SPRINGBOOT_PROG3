package com.Spring_Hotel.Booking.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotNull(message = "Room number is required")
    @Min(value = 1, message = "Room number must be between 1 and 9")
    @Max(value = 9, message = "Room number must be between 1 and 9")
    private Integer roomNumber;

    @NotBlank(message = "Room description is required")
    private String roomDescription;

    @NotNull(message = "Booking date is required")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate bookingDate;
}