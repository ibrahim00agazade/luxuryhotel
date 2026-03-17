package com.example.luxuryhotel.service.impl;

import com.example.luxuryhotel.dto.request.CampaignRequest;
import com.example.luxuryhotel.dto.response.CampaignResponse;
import com.example.luxuryhotel.entity.Campaign;
import com.example.luxuryhotel.repository.CampaignRepository;
import com.example.luxuryhotel.service.CampaignService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CampaignServiceImpl implements CampaignService {

    private final CampaignRepository campaignRepository;

    @Override
    public List<CampaignResponse> getActiveCampaigns() {
        // Repository-dəki yeni ad: findByActiveTrue()
        return campaignRepository.findByActiveTrue().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<CampaignResponse> getAllCampaigns() {
        return campaignRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void createCampaign(CampaignRequest request) {
        Campaign campaign = Campaign.builder()
                .title(request.title())
                .description(request.description())
                .type(request.type())
                .discountPercentage(request.discountPercentage())
                .startDate(request.startDate())
                .endDate(request.endDate())
                .active(true)
                .build();
        campaignRepository.save(campaign);
    }

    private CampaignResponse mapToResponse(Campaign campaign) {
        return new CampaignResponse(
                campaign.getId(),
                campaign.getTitle(),
                campaign.getDescription(),
                campaign.getType(),
                campaign.getDiscountPercentage(),
                campaign.getStartDate(),
                campaign.getEndDate(),
                campaign.getActive() // Lombok @Getter sayəsində getActive() işləyir
        );
    }
}