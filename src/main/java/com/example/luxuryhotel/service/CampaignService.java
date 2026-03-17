package com.example.luxuryhotel.service;

import com.example.luxuryhotel.dto.request.CampaignRequest;
import com.example.luxuryhotel.dto.response.CampaignResponse;
import java.util.List;

public interface CampaignService {
    List<CampaignResponse> getActiveCampaigns();
    List<CampaignResponse> getAllCampaigns();
    void createCampaign(CampaignRequest request);
}