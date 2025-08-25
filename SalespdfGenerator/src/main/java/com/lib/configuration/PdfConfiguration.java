package com.lib.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class PdfConfiguration {
	
@Bean
public RestTemplate restTemplate() {
	return new RestTemplate();
	
}
}
