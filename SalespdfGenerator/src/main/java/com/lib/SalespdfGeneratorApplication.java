package com.lib;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.lib.controller","com.lib.service","com.lib.configuration"})
public class SalespdfGeneratorApplication {

	public static void main(String[] args) {
		SpringApplication.run(SalespdfGeneratorApplication.class, args);
	}

}
