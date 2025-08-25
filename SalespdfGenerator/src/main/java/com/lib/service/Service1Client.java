package com.lib.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.autoconfigure.metrics.MetricsProperties.Data;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.lib.model.Sale;
//This class is used to connect saleSimulator app and invode fetchallsaleDetail method and fetch sales details 
@Service
public class Service1Client {
    private final RestTemplate restTemplate;

    @Value("${service1.url}")
    private String service1Url;

    public Service1Client(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Sale> fetchSalesDetails() {
        ResponseEntity<List<Sale>> response = restTemplate.exchange(
            service1Url + "/getAllSaledetails",
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<Sale>>() {}
        );
        return response.getBody();
    }
}
