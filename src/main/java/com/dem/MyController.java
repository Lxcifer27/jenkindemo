package com.dem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	@GetMapping("/")
	public String Home() {
		return "K8S Demo...";
	}
	@GetMapping("/home")
	public String Home2() {
		return "Welcome to K8S Demo controller";
	}
	@GetMapping("/home3")
	public String Home3() {
		return "Welcome to Jenkin demo2 controller";
	}
}