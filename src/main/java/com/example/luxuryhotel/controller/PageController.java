package com.example.luxuryhotel.controller;

import com.example.luxuryhotel.entity.ContactMessage;
import com.example.luxuryhotel.entity.Room;
import com.example.luxuryhotel.repository.ContactMessageRepository;
import com.example.luxuryhotel.service.RoomService;
import com.example.luxuryhotel.service.ReservationService;
import com.example.luxuryhotel.dto.request.ReservationRequest;
import com.example.luxuryhotel.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class PageController {

    private final RoomService roomService;
    private final ReservationService reservationService;
    private final ContactMessageRepository contactMessageRepository;

    @GetMapping("/rooms")
    public String getRooms(Model model, HttpServletRequest request) {
        request.getSession();
        List<Room> rooms = roomService.getAllRooms();
        model.addAttribute("rooms", rooms);
        return "rooms";
    }

    @GetMapping("/about")
    public String aboutPage(HttpServletRequest request) {
        request.getSession();
        return "about";
    }

    @GetMapping("/contact")
    public String contactPage(HttpServletRequest request) {
        request.getSession();
        return "contact";
    }

    @PostMapping("/contact")
    public String submitContact(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String message,
            RedirectAttributes redirectAttributes) {
        try {
            ContactMessage msg = ContactMessage.builder()
                    .name(name)
                    .email(email)
                    .message(message)
                    .build();
            contactMessageRepository.save(msg);
            redirectAttributes.addFlashAttribute("successMessage", "Your message has been sent successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to send message. Please try again.");
        }
        return "redirect:/contact";
    }

    @GetMapping("/blog")
    public String blogPage(HttpServletRequest request) {
        request.getSession();
        return "blog";
    }

    @GetMapping("/booknow")
    public String showBookNow(
            @RequestParam(required = false) Long roomId,
            Model model,
            HttpServletRequest request) {
        request.getSession();

        if (roomId == null) {
            // Guard: prevent "id must not be null" if user navigates here directly
            return "redirect:/rooms";
        }

        List<Room> rooms = roomService.getAllRooms();
        model.addAttribute("rooms", rooms);
        model.addAttribute("roomId", roomId);
        return "booknow";
    }

    @PostMapping("/booknow")
    public String processBookNow(
            @ModelAttribute ReservationRequest reservationRequest,
            @AuthenticationPrincipal CustomUserDetails userDetails,
            RedirectAttributes redirectAttributes) {

        if (userDetails == null) {
            redirectAttributes.addFlashAttribute("error", "You must be logged in to make a reservation.");
            return "redirect:/login";
        }

        try {
            reservationService.createReservation(userDetails.getId(), reservationRequest);
            redirectAttributes.addFlashAttribute("successMessage", "Reservation created successfully!");
            return "redirect:/reservations/my";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/booknow";
        }
    }
}