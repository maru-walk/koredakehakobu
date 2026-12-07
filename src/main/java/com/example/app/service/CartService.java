package com.example.app.service;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import com.example.app.domain.CartItem;

public interface CartService {
	List<CartItem> getCart(HttpSession session);
	void addItem(int productId,int quantity, HttpSession session);
	
	int getTotalAmount(HttpSession session);
	void updateQuantity(int productId, int quantity,HttpSession session);
	void removeItem(int productId, HttpSession session);
	
	
}
