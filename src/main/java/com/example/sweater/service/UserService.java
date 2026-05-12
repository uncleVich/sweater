package com.example.sweater.service;

import com.example.sweater.domain.Role;
import com.example.sweater.domain.User;
import com.example.sweater.repos.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepo.findByUsername(username);
    }

    public boolean addUser(User user, String confirmPassword) {
        // Валидация: проверка на пустые значения
        if (!StringUtils.hasText(user.getUsername())) {
            return false;
        }

        if (!StringUtils.hasText(user.getPassword())) {
            return false;
        }

        // Валидация: пароль должен совпадать с подтверждением
        if (!user.getPassword().equals(confirmPassword)) {
            return false;
        }

        // Проверка: пользователь уже существует
        if (userRepo.findByUsername(user.getUsername()) != null) {
            return false;
        }

        // Хеширование пароля
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setActive(true);
        user.setRoles(java.util.Collections.singleton(Role.USER));

        userRepo.save(user);
        return true;
    }

    public boolean isUserExists(String username) {
        return userRepo.findByUsername(username) != null;
    }

    public Iterable<User> findAllUsers() {
        return userRepo.findAll();
    }

    public void updateUser(User user, String username, Map<String, String> form) {
        // Валидация имени пользователя
        if (!StringUtils.hasText(username)) {
            throw new IllegalArgumentException("Имя пользователя не может быть пустым");
        }

        user.setUsername(username);

        Set<String> roles = Arrays.stream(Role.values())
                .map(Role::name)
                .collect(Collectors.toSet());

        user.getRoles().clear();

        for (String key : form.keySet()) {
            if (roles.contains(key)) {
                user.getRoles().add(Role.valueOf(key));
            }
        }

        userRepo.save(user);
    }
}
