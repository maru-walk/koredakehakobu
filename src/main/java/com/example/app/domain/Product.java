package com.example.app.domain;

import java.time.LocalDateTime;

import lombok.Data;



@Data
public class Product {
	private int productId;
	private String productName;
	private int price;
	private String description;
	private String image;
	private Boolean isActive;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
}
