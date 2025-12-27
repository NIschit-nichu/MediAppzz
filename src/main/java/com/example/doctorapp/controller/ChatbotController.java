package com.example.doctorapp.controller;

import com.example.doctorapp.service.ChatbotService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user/chat")
public class ChatbotController {

    private final ChatbotService chatbotService;

    public ChatbotController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @PostMapping
    public String chat(@RequestParam("message") String message, Model model) {
        String reply = chatbotService.ask(message);
        model.addAttribute("userMessage", message);
        model.addAttribute("botReply", reply);
        return "user/dashboard"; // same page with updated reply
    }
}
