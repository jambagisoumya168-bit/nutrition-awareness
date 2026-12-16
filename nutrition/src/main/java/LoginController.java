package com.example.nutrition;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String checkLogin(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        if (username.equals("admin") &&
            password.equals("1234")) {

            return "redirect:/";
        } else {
            model.addAttribute("error",
                    "Invalid username or password!");
            return "login";
        }
    }
}