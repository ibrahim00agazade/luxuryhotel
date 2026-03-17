package com.example.luxuryhotel.controller;

import com.example.luxuryhotel.dto.request.ReservationRequest;
import com.example.luxuryhotel.dto.response.ReservationResponse;
import com.example.luxuryhotel.security.CustomUserDetails;
import com.example.luxuryhotel.service.ReservationService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public String createReservation(
            @ModelAttribute ReservationRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails,
            RedirectAttributes redirectAttributes) {

        if (userDetails == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "You must be logged in to make a reservation");
            return "redirect:/login";
        }

        try {
            reservationService.createReservation(userDetails.getId(), request);
            redirectAttributes.addFlashAttribute("successMessage", "Reservation created successfully!");
            return "redirect:/reservations/my";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/rooms";
        }
    }

    @GetMapping("/my")
    public String getUserReservations(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            Model model) {

        if (userDetails == null) {
            return "redirect:/login";
        }

        List<ReservationResponse> reservations = reservationService.getUserReservations(userDetails.getId());
        model.addAttribute("reservations", reservations);
        return "reservations";
    }
}
