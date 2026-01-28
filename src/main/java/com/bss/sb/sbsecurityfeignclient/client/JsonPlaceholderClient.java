package com.bss.sb.sbsecurityfeignclient.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.bss.sb.sbsecurityfeignclient.config.FeignConfig;

@FeignClient(name = "jsonPlaceholder", url = "https://jsonplaceholder.typicode.com", configuration = FeignConfig.class)
public interface JsonPlaceholderClient {
	@GetMapping("/posts/{id}")
    String getPost(@PathVariable("id") Long id);
}
