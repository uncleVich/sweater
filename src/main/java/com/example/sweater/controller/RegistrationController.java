package com.example.sweater.controller;

import com.example.sweater.domain.User;
import com.example.sweater.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class RegistrationController {

    @Autowired
    private UserService userService;

    @GetMapping("/registration")
    public String registration() {
        return "registration";
    }

    @PostMapping("/registration")
    public String addUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Map<String, Object> model) {

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        boolean success = userService.addUser(user, confirmPassword);

        if (!success) {
            // Определяем причину ошибки
            if (!userService.isUserExists(username)) {
                if (!password.equals(confirmPassword)) {
                    model.put("message", "Пароли не совпадают");
                } else {
                    model.put("message", "Пустое имя пользователя или пароль");
                }
            } else {
                model.put("message", "Пользователь уже существует");
            }
            return "registration";
        }

        return "redirect:/login";
    }
}
