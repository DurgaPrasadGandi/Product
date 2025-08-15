package com.app.product.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.app.product.entity.Product;
import com.app.product.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository repo;
	
	public Boolean addProduct(Product product) {
		Product prod=repo.save(product);
		
		return product.getId() != null;
	}

	public Optional<Product> getProduct(Long id) {
		Optional<Product> product=repo.findById(id);
		return product;
		
	}
}
