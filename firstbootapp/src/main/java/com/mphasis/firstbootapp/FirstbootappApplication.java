package com.mphasis.firstbootapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.mphasis.firstbootapp.service.GreetService;
import com.mphasis.firstbootapp.service.StockService;

@SpringBootApplication
public class FirstbootappApplication {
	
	@Autowired
	private GreetService greetService;

	@Autowired
	private StockService stockService;
	
	public static void main(String[] args) {
		SpringApplication.run(FirstbootappApplication.class, args);
	}
	
	@Bean
	CommandLineRunner commandLineRunner() {
		return(args)->{
			System.out.println("Hello World!!");
			System.out.println(greetService.greet());
			System.out.println(stockService.getStock("p1"));
		};
	}

}
