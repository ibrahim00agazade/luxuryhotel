package com.example.luxuryhotel.controller.admin;

import com.example.luxuryhotel.dto.response.ReservationResponse;
import com.example.luxuryhotel.dto.response.ReservationStats;
import com.example.luxuryhotel.service.ReservationService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/reservations")
@RequiredArgsConstructor
public class AdminReservationController {

    private final ReservationService reservationService;

    @GetMapping
    public String getAllReservations(Model model) {
        List<ReservationResponse> reservations = reservationService.getAllReservations();
        ReservationStats stats = reservationService.getReservationStatistics();

        model.addAttribute("reservations", reservations);
        model.addAttribute("stats", stats);

        return "admin/reservations";
    }
}
