package com.bss.sb.sbsecurityfeignclient.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	@GetMapping("/hello")
    public String hello() {
        return "Hello, secured world!";
    }
	
	@GetMapping("/gm")
    public ResponseEntity<String> goodMorning() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Custom-Header", "my-value");
        return ResponseEntity.ok()
                .headers(headers)
                .body("Good Morning, world!");
    }

}
