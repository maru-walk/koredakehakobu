package com.example.app.service;

import java.util.ArrayList;
import java.util.List;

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
		
		if(quantity<=0) {
			return;
		}
		
		Product product = productService.searchById(productId);
		
		if(product==null) {
			return;
		}
		List<CartItem> cart = getCart(session);
		
		//ここから新規追加する
		for(CartItem item: cart) {
			
			if(item.getProductId()==productId) {
				item.setQuantity(item.getQuantity()+quantity);
				return;
			}//if文の終了
		}	//★for文の終了
		//かごにない商品をカートに追加
		
		CartItem newItem = new CartItem();
		newItem.setProductId(product.getProductId());
		newItem.setProductName(product.getProductName());
		newItem.setPrice(product.getPrice());
		newItem.setImage(product.getImage());
		newItem.setQuantity(quantity);
		cart.add(newItem);
		
	}//addItemメソッドの終了
	
	@Override
	public int getTotalAmount(HttpSession session) {
		
		//カート内の商品情報を取得する
		List<CartItem> cart = getCart(session);
		
		//合計金額の初期値を設定する
		int total = 0;
		
		//商品を1件ずつ取り出す
		for(CartItem item:cart) {
			
			total += item.getSubtotal();
		}
		return total;
		
	}
	
	@Override
	public void updateQuantity(int productId,int quantity,HttpSession session) {
		if(quantity<=0) {
			return;
		}
		List<CartItem> cart = getCart(session);
		for(CartItem item : cart) {
			
			if(item.getProductId() == productId) {
				
				item.setQuantity(quantity);
				
				return;
				
			}
			
			
		}
		
	}
	
	
	
	
}//CartServiceImplクラスの終了
