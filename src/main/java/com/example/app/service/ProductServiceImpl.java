package com.example.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.app.domain.Product;
import com.example.app.mapper.ProductMapper;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service

public class ProductServiceImpl implements ProductService{

	private final ProductMapper productMapper;
	
	@Override
	public List<Product> searchAll(){
	return productMapper.selectProducts();
	}              
	 @Override
	    public Product searchById(int productId) {
	        return productMapper.selectProductById(productId);
	    }
	
}
