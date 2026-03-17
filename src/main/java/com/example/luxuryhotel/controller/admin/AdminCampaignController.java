package com.example.luxuryhotel.controller.admin;

import com.example.luxuryhotel.dto.request.CampaignRequest;
import com.example.luxuryhotel.service.CampaignService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/campaigns")
@RequiredArgsConstructor
public class AdminCampaignController {

    private final CampaignService campaignService;

    @GetMapping
    public String listCampaigns(Model model) {
        model.addAttribute("campaigns", campaignService.getAllCampaigns());
        return "admin/campaigns";
    }

    @PostMapping
    public String createCampaign(@ModelAttribute CampaignRequest request) {
        campaignService.createCampaign(request);
        return "redirect:/admin/campaigns";
    }
}