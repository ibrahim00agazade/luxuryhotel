package com.example.luxuryhotel.service;

import com.example.luxuryhotel.dto.request.ReservationRequest;
import com.example.luxuryhotel.dto.response.ReservationResponse;
import com.example.luxuryhotel.dto.response.ReservationStats;
import java.time.LocalDate;
import java.util.List;

public interface ReservationService {

    ReservationResponse createReservation(Long userId, ReservationRequest request);

    List<ReservationResponse> getUserReservations(Long userId);

    List<ReservationResponse> getAllReservations();

    ReservationStats getReservationStatistics();

    boolean isRoomAvailable(Long roomId, LocalDate checkInDate, LocalDate checkOutDate);
}