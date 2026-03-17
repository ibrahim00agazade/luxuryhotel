package com.example.luxuryhotel.dto.request;

import com.example.luxuryhotel.enums.CampaignType;
import java.time.LocalDate;

public record CampaignRequest(
        String title,
        String description,
        CampaignType type,
        Double discountPercentage,
        LocalDate startDate,
        LocalDate endDate,
        Boolean isActive
) {}
