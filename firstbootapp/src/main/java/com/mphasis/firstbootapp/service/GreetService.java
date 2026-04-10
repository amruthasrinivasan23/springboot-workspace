package com.mphasis.firstbootapp.service;

import org.springframework.stereotype.Service;

@Service
public class GreetService {

	public String greet() {
		return "Welcome to Spring Boot";
	}
}
