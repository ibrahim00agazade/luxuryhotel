package com.example.luxuryhotel.service.impl;

import com.example.luxuryhotel.dto.request.ReservationRequest;
import com.example.luxuryhotel.dto.response.ReservationResponse;
import com.example.luxuryhotel.dto.response.ReservationStats;
import com.example.luxuryhotel.entity.Reservation;
import com.example.luxuryhotel.entity.Room;
import com.example.luxuryhotel.entity.User;
import com.example.luxuryhotel.enums.ReservationStatus;
import com.example.luxuryhotel.repository.ReservationRepository;
import com.example.luxuryhotel.repository.RoomRepository;
import com.example.luxuryhotel.repository.UserRepository;
import com.example.luxuryhotel.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    @Override
    public boolean isRoomAvailable(Long roomId, LocalDate checkInDate, LocalDate checkOutDate) {
        return !reservationRepository.existsByRoomIdAndStatusAndCheckInDateLessThanEqualAndCheckOutDateGreaterThanEqual(
                roomId, ReservationStatus.CONFIRMED, checkOutDate, checkInDate);
    }

    @Override
    @Transactional
    public ReservationResponse createReservation(Long userId, ReservationRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Room room = roomRepository.findById(request.roomId())
                .orElseThrow(() -> new RuntimeException("Room not found"));

        if (!isRoomAvailable(room.getId(), request.checkInDate(), request.checkOutDate())) {
            throw new RuntimeException("Room is not available for selected dates.");
        }

        long daysBetween = ChronoUnit.DAYS.between(request.checkInDate(), request.checkOutDate());
        if (daysBetween <= 0) {
            throw new IllegalArgumentException("Check-out date must be after check-in date.");
        }

        BigDecimal totalDays = BigDecimal.valueOf(daysBetween);

        // DÜZƏLİŞ 1: Sənin bazana uyğun 'getPricePerNight()' yazıldı
        BigDecimal roomPrice = room.getPricePerNight();

        BigDecimal totalPrice = roomPrice.multiply(totalDays);

        String maskedCard = maskCardNumber(request.cardNumber());

        Reservation reservation = Reservation.builder()
                .user(user)
                .room(room)
                .checkInDate(request.checkInDate())
                .checkOutDate(request.checkOutDate())
                .guestCount(request.guestCount() != null ? request.guestCount() : 1)
                .totalPrice(totalPrice)
                .maskedCardNumber(maskedCard)
                .status(ReservationStatus.PENDING)
                .build();

        Reservation savedReservation = reservationRepository.save(reservation);
        return mapToResponse(savedReservation);
    }

    @Override
    public List<ReservationResponse> getUserReservations(Long userId) {
        return reservationRepository.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationResponse> getAllReservations() {
        return reservationRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ReservationStats getReservationStatistics() {
        LocalDate now = LocalDate.now();

        long lastMonthCount = reservationRepository.countByCheckInDateGreaterThanEqual(now.minusMonths(1));
        BigDecimal lastMonthRev = reservationRepository.sumTotalPriceFromDate(now.minusMonths(1));

        long lastSixMonthsCount = reservationRepository.countByCheckInDateGreaterThanEqual(now.minusMonths(6));
        BigDecimal lastSixMonthsRev = reservationRepository.sumTotalPriceFromDate(now.minusMonths(6));

        long lastYearCount = reservationRepository.countByCheckInDateGreaterThanEqual(now.minusYears(1));
        BigDecimal lastYearRev = reservationRepository.sumTotalPriceFromDate(now.minusYears(1));

        return new ReservationStats(
                lastMonthCount,
                lastMonthRev != null ? lastMonthRev : BigDecimal.ZERO,
                lastSixMonthsCount,
                lastSixMonthsRev != null ? lastSixMonthsRev : BigDecimal.ZERO,
                lastYearCount,
                lastYearRev != null ? lastYearRev : BigDecimal.ZERO);
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.isEmpty()) {
            return null;
        }
        String cleaned = cardNumber.replaceAll("\\s+", "");
        if (cleaned.length() < 4) {
            return "**** **** **** ****";
        }
        String lastFour = cleaned.substring(cleaned.length() - 4);
        return "**** **** **** " + lastFour;
    }

    private ReservationResponse mapToResponse(Reservation reservation) {
        // DÜZƏLİŞ 2: Sənin DTO-na uyğun tam 10 parametr düzgün ardıcıllıqla əlavə
        // edildi!
        return new ReservationResponse(
                reservation.getId(),
                reservation.getRoom().getId(),
                reservation.getUser().getId(),
                reservation.getRoom().getRoomNumber(),
                reservation.getRoom().getType(),
                reservation.getCheckInDate(),
                reservation.getCheckOutDate(),
                reservation.getTotalPrice(),
                reservation.getGuestCount(),
                reservation.getStatus());
    }
}