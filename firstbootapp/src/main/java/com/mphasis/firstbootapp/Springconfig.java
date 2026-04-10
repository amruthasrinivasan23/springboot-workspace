package com.mphasis.firstbootapp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.mphasis.firstbootapp.service.StockService;

@Configuration
public class Springconfig {

	@Bean
	@Scope("singleton")
	StockService stockService() {
		return new StockService();
	}
}
