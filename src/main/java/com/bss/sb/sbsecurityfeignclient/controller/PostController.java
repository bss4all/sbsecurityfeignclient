package com.bss.sb.sbsecurityfeignclient.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.bss.sb.sbsecurityfeignclient.service.PostService;

@RestController
public class PostController {
	private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }

    @GetMapping("/posts/{id}")
    public String getPost(@PathVariable Long id) {
        return service.fetchPost(id);
    }
}
