package com.prasant.springOAuthDemo;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;



@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		
		http.
		authorizeHttpRequests(req-> req.anyRequest().authenticated())
		.oauth2Client(Customizer.withDefaults());
		return http.build();
	}

}
