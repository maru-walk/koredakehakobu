package com.example.app.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.app.domain.Product;

@Mapper
public interface ProductMapper {
List<Product>selectProducts();

Product selectProductById(int productId);

}
