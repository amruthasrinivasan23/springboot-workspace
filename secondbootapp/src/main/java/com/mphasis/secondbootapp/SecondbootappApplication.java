package com.mphasis.secondbootapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.mphasis.secondbootapp.dao.ContactDAO;

@SpringBootApplication
public class SecondbootappApplication {
	@Autowired
	private ContactDAO contactDAO;
	
	public static void main(String[] args) {
		SpringApplication.run(SecondbootappApplication.class, args);
	}
	@Bean
	CommandLineRunner commandLineRunner() {
		return(args)->{
			contactDAO.findAll().stream().forEach(c->System.out.println(c.getName()+","+c.getEmail()));
		};
	}
}
