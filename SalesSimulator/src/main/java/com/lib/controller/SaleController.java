package com.lib.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lib.model.Sale;
import com.lib.repository.SaleRepository;

@RestController
@RequestMapping("/saleDetails/")
public class SaleController {
@Autowired
public SaleRepository salerepo;


	@PostMapping("/add")
	public  ResponseEntity<String> createSale( @RequestBody Sale s) {
	salerepo.save(s);
	String name=s.getName();
	double pricee=s.getPrice(); 
	return ResponseEntity.status(HttpStatus.OK).body("added successfully"+" "+name+" "+pricee);
	}
	
	@GetMapping("/getAllSaledetails")
	public List<Sale> getAllSales(){
		return salerepo.findAll();
	}
	
	
}
