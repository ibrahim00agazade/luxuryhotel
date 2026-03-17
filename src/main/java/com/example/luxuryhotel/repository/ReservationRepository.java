package com.example.luxuryhotel.repository;

import com.example.luxuryhotel.entity.Reservation;
import com.example.luxuryhotel.enums.ReservationStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUserId(Long userId);

    boolean existsByRoomIdAndStatusAndCheckInDateLessThanEqualAndCheckOutDateGreaterThanEqual(
            Long roomId,
            ReservationStatus status,
            LocalDate checkOutDate,
            LocalDate checkInDate
    );

    long countByCheckInDateGreaterThanEqual(LocalDate date);

    @Query("SELECT COALESCE(SUM(r.totalPrice), 0) FROM Reservation r WHERE r.checkInDate >= :startDate")
    BigDecimal sumTotalPriceFromDate(@Param("startDate") LocalDate startDate);
}