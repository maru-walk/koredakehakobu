package com.example.app.service;

import java.util.List;
import java.util.ArrayList;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.example.app.domain.CartItem;

import com.example.app.domain.Product;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService{
	
	private final ProductService productService;
	
	@Override
	public List<CartItem>getCart(HttpSession session){
		
		List<CartItem> cart =
				(List<CartItem>) session.getAttribute("cart");
		
		if(cart == null) {
			
			cart = new ArrayList<>();
			session.setAttribute("cart",cart);
		}
		
		
		return cart;
	}
	
	
	@Override
	public void  addItem(int productId,int quantity,HttpSession session){
		
	}
	
}
