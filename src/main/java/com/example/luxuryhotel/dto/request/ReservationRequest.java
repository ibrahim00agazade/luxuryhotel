package com.example.luxuryhotel.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record ReservationRequest(
                @NotNull(message = "Room ID cannot be null") Long roomId,

                @NotNull(message = "Check-in date cannot be null") @FutureOrPresent(message = "Check-in date must be today or in the future") LocalDate checkInDate,

                @NotNull(message = "Check-out date cannot be null") @FutureOrPresent(message = "Check-out date must be today or in the future") LocalDate checkOutDate,

                Integer guestCount,

                String cardNumber,

                Double totalPrice,

                String paymentType) {
}