package com.example.nutrition;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ContactController {

    static List<String> messages = new ArrayList<>();

    @PostMapping("/contact")
    public String submit(
        @RequestParam String name,
        @RequestParam String email,
        @RequestParam String phone,
        @RequestParam String message) {

        messages.add(
            "Name: " + name +
            " | Email: " + email +
            " | Phone: " + phone +
            " | Message: " + message
        );

        return "redirect:/messages";
    }

    @GetMapping("/messages")
    public String showMessages(Model model) {
        model.addAttribute("messages", messages);
        return "messages";
    }
}