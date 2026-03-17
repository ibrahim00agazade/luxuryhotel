package com.example.luxuryhotel.dto.response;

import com.example.luxuryhotel.enums.CampaignType;
import java.time.LocalDate;

public record CampaignResponse(
        Long id,
        String title,
        String description,
        com.example.luxuryhotel.enums.CampaignType type,
        Double discountPercentage,
        java.time.LocalDate startDate,
        java.time.LocalDate endDate,
        boolean isActive
) {}