package com.bss.sb.sbsecurityfeignclient.service;

import org.springframework.stereotype.Service;

import com.bss.sb.sbsecurityfeignclient.client.JsonPlaceholderClient;

@Service
public class PostService {
	private final JsonPlaceholderClient client;

    public PostService(JsonPlaceholderClient client) {
        this.client = client;
    }

    public String fetchPost(Long id) {
        return client.getPost(id);
    }
}
