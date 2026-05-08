package com.example.secureboardpractice1.domain.comment.controller;

import com.example.secureboardpractice1.domain.comment.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

}
