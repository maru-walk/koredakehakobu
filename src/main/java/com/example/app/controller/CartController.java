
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


    // ① カート画面の表示

    @GetMapping
    public String showCart(Model model, HttpSession session) {

        // カート内の商品情報を取得する
        List<CartItem> cart = cartService.getCart(session);

        // 合計金額を取得する
        int totalAmount = cartService.getTotalAmount(session);

        // カート情報をHTMLに渡す
        model.addAttribute("cart", cart);

        // 合計金額をHTMLに渡す
        model.addAttribute("totalAmount", totalAmount);

        return "cart";

    }


    // ② 商品の追加

    @PostMapping("/add")
    public String addItem(
            @RequestParam("productId") int productId,
            @RequestParam("quantity") int quantity,
            HttpSession session) {

        cartService.addItem(productId, quantity, session);

        return "redirect:/cart";

    }


    // ③ 数量の変更

    @PostMapping("/update")
    public String updateQuantity(
            @RequestParam("productId") int productId,
            @RequestParam("quantity") int quantity,
            HttpSession session) {

        cartService.updateQuantity(productId, quantity, session);

        return "redirect:/cart";

    }


    // ④ 商品の削除

    @PostMapping("/remove")
    public String removeItem(
            @RequestParam("productId") int productId,
            HttpSession session) {

        cartService.removeItem(productId, session);

        return "redirect:/cart";

    }

}
