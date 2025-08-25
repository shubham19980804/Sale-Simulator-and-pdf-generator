package com.lib;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class SalesSimulatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(SalesSimulatorApplication.class, args);
	}

}
