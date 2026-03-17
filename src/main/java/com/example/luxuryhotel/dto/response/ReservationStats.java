package com.example.luxuryhotel.dto.response;

import java.math.BigDecimal;

public record ReservationStats(
        long lastMonthCount,
        BigDecimal lastMonthRevenue,
        long lastSixMonthsCount,
        BigDecimal lastSixMonthsRevenue,
        long lastYearCount,
        BigDecimal lastYearRevenue
) {}
