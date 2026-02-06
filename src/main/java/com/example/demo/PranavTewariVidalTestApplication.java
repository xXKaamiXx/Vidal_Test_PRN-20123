package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demo.service.WebhookService;

@SpringBootApplication
public class PranavTewariVidalTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(PranavTewariVidalTestApplication.class, args);
	}
	
	@Bean
	CommandLineRunner run(WebhookService service) {
		return args -> { service.runonStartup(); };
	}

}
