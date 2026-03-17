package com.example.luxuryhotel.controller;

import com.example.luxuryhotel.dto.response.CampaignResponse;
import com.example.luxuryhotel.service.CampaignService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalControllerAdvice {

    private final CampaignService campaignService;

    // Bu metod sayəsində "activeCampaigns" dəyişəni layihədəki BÜTÜN HTML səhifələrinə avtomatik göndəriləcək!
    @ModelAttribute("activeCampaigns")
    public List<CampaignResponse> globalCampaigns(HttpServletRequest request) {
        request.getSession();
        return campaignService.getActiveCampaigns();
    }
}