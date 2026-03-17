package com.example.luxuryhotel.controller;

import com.example.luxuryhotel.entity.Room;
import com.example.luxuryhotel.service.RoomService;
import com.example.luxuryhotel.service.CampaignService;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;
    private final CampaignService campaignService;



    @GetMapping("/rooms/{id}")
    public String getRoomDetails(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Room> roomOpt = roomService.getRoomById(id);
        if (roomOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Requested room was not found.");
            return "redirect:/rooms";
        }

        model.addAttribute("room", roomOpt.get());
        model.addAttribute("activeCampaigns", campaignService.getActiveCampaigns());
        return "room-detail";
    }
}

