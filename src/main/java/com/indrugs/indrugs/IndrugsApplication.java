package com.indrugs.indrugs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class IndrugsApplication {
	public static void main(String[] args) {
		SpringApplication.run(IndrugsApplication.class, args);
	}
	@GetMapping("/")
	public String home() {
		return "index";
	}
}
