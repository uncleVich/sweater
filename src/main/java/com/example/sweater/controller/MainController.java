package com.example.sweater.controller;

import com.example.sweater.domain.Message;
import com.example.sweater.domain.User;
import com.example.sweater.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class MainController {
    @Autowired
    private MessageService messageService;

    @Value("${upload.path}")
    private String uploadPath;

    @GetMapping("/")
    public String greeting(Model model) {
        return "greeting";
    }

    @GetMapping("/main")
    public String main(
            @RequestParam(required = false, defaultValue = "") String filter, 
            @RequestParam(value = "page", defaultValue = "0") int page,
            Model model) {
        
        Page<Message> messagesPage = messageService.getMessages(filter, page);

        model.addAttribute("messages", messagesPage.getContent());
        model.addAttribute("filter", filter);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", messagesPage.getTotalPages());
        model.addAttribute("hasNext", page < messagesPage.getTotalPages() - 1);
        model.addAttribute("hasPrevious", page > 0);

        return "main";
    }

    @PostMapping("/main")
    public String add(
            @AuthenticationPrincipal User user,
            @RequestParam String text,
            @RequestParam String tag, 
            Model model,
            @RequestParam("file") MultipartFile file
            ) {
        try {
            messageService.addMessage(text, tag, user, file);
            return "redirect:/main";
        } catch (IllegalArgumentException e) {
            model.addAttribute("message", e.getMessage());
            model.addAttribute("filter", tag);
            Page<Message> messagesPage = messageService.getMessages(tag, 0);
            model.addAttribute("messages", messagesPage.getContent());
            return "main";
        } catch (Exception e) {
            model.addAttribute("message", "Ошибка при сохранении сообщения");
            model.addAttribute("filter", "");
            Page<Message> messagesPage = messageService.getMessages("", 0);
            model.addAttribute("messages", messagesPage.getContent());
            return "main";
        }
    }
}