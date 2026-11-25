package com.example.app.service;

import java.util.List;

import com.example.app.domain.Product;

public interface ProductService {

	List<Product> searchAll();
	Product searchById(int  productId);
	
}
