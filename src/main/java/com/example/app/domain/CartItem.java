package com.example.app.domain;

import lombok.Data;

@Data
public class CartItem {

	 private int productId;
		private String productName;
		private int price;
		private String image;
		private int quantity;
		
		public int getSubtotal() {
		    return price*quantity;
		}
		
}
