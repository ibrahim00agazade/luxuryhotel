package com.example.luxuryhotel.controller.admin;

import com.example.luxuryhotel.entity.ContactMessage;
import com.example.luxuryhotel.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin/messages")
@RequiredArgsConstructor
public class AdminMessagesController {

    private final ContactMessageRepository contactMessageRepository;

    @GetMapping
    public String listMessages(Model model) {
        List<ContactMessage> messages = contactMessageRepository.findAllByOrderBySentAtDesc();
        long unreadCount = contactMessageRepository.countByReadFalse();
        model.addAttribute("messages", messages);
        model.addAttribute("unreadCount", unreadCount);
        return "admin/messages";
    }

    @PostMapping("/mark-read/{id}")
    public String markAsRead(@PathVariable Long id) {
        if (id == null)
            return "redirect:/admin/messages";
        contactMessageRepository.findById(id).ifPresent(msg -> {
            msg.setRead(true);
            contactMessageRepository.save(msg);
        });
        return "redirect:/admin/messages";
    }

    @PostMapping("/delete/{id}")
    public String deleteMessage(@PathVariable Long id) {
        if (id == null)
            return "redirect:/admin/messages";
        contactMessageRepository.deleteById(id);
        return "redirect:/admin/messages";
    }
}
