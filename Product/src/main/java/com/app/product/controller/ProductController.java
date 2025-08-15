package com.app.product.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.product.entity.Product;
import com.app.product.service.ProductService;

@RestController
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	@PostMapping("/add")
	public ResponseEntity<String> addProduct(@RequestBody Product product){
		System.out.println(product.getName());
		Boolean prod=service.addProduct(product);
		if(prod == true) {
			return new ResponseEntity<>("Product saved Successfully",HttpStatus.OK);
		}
		return new ResponseEntity<>("Product is not saved",HttpStatus.INTERNAL_SERVER_ERROR);
		
		
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<String> getProduct(@PathVariable Long id){
		Optional<Product> product=service.getProduct(id);
		
		
		if(!product.isEmpty()) {
			return new ResponseEntity<>("Get Product Id = "+product, HttpStatus.OK);
		}
		
		return new ResponseEntity<>("Id is not found ",HttpStatus.BAD_REQUEST);
		 
	}

}
