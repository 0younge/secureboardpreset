package com.example.secureboardpractice1.domain.user.controller;

import com.example.secureboardpractice1.domain.user.repository.UserRepository;
import com.example.secureboardpractice1.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

}
