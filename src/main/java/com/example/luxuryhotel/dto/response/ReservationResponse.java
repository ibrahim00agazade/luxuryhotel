package com.example.luxuryhotel.dto.response;

import com.example.luxuryhotel.enums.ReservationStatus;
import com.example.luxuryhotel.enums.RoomType;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservationResponse(
        Long id,
        Long roomId,
        Long userId,
        String roomNumber,
        RoomType roomType,
        LocalDate checkInDate,
        LocalDate checkOutDate,
        BigDecimal totalPrice,
        Integer guestCount,
        ReservationStatus status
) {}