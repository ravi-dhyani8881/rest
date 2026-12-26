package com.spring.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(scanBasePackages = {
	    "com.spring.rest.controller",
	    "com.spring.rest.util",
	    "com.spring.rest.service",
	    "com.spring.rest.*"
	})
@SpringBootApplication(exclude = { UserDetailsServiceAutoConfiguration.class })
public class RestApplication {
	public static void main(String[] args) {
		SpringApplication.run(RestApplication.class, args);
	}
}
