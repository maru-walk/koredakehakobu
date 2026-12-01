package com.example.app.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.app.domain.CartItem;
import com.example.app.service.CartService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {
	
	private final CartService cartService;
	
	@GetMapping
	public String showCart(Model model,HttpSession session) {
		List<CartItem> cart = cartService.getCart(session);
		model.addAttribute("cart",cart);
		
		return "cart";
	}
	
	@PostMapping("/add")
	public String addItem(
		
			@RequestParam("productId")int productId,
			@RequestParam("quantity")int quantity,
			
			HttpSession session) {
		
	cartService.addItem(productId,quantity,session);
		return "redirect:/cart";
	}
	

}
