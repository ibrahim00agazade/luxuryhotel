package com.example.luxuryhotel.controller;

import com.example.luxuryhotel.security.CustomUserDetails;
import com.example.luxuryhotel.service.CampaignService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final CampaignService campaignService;

    @GetMapping({"", "/", "/index"})
    public String home(Model model, @AuthenticationPrincipal CustomUserDetails principal, HttpServletRequest request) {
        request.getSession();
        if (principal != null) {
            model.addAttribute("username", principal.getUsername());
        }
        model.addAttribute("activeCampaigns", campaignService.getActiveCampaigns());
        return "index";
    }
}
