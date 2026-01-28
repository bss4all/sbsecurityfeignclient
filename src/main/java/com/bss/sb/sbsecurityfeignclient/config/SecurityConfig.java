package com.bss.sb.sbsecurityfeignclient.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	private final PasswordEncoder passwordEncoder;
	
	public SecurityConfig(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }
	
	@Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.builder()
                .username("sudhamsh")
                .password(passwordEncoder.encode("pass123"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user);
    }

}
