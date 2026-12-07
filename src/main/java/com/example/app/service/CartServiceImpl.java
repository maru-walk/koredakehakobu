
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
public class CartServiceImpl implements CartService {

    private final ProductService productService;


    // ① カート情報の取得

    @Override
    public List<CartItem> getCart(HttpSession session) {

        List<CartItem> cart =
                (List<CartItem>) session.getAttribute("cart");

        if (cart == null) {

            cart = new ArrayList<>();

            session.setAttribute("cart", cart);

        }

        return cart;

    }


    // ② 商品の追加

    @Override
    public void addItem(int productId, int quantity, HttpSession session) {

        // 数量が0以下の場合は処理を終了する
        if (quantity <= 0) {
            return;
        }

        // 商品IDから商品情報を取得する
        Product product = productService.searchById(productId);

        // 商品が存在しない場合は処理を終了する
        if (product == null) {
            return;
        }

        // カート情報を取得する
        List<CartItem> cart = getCart(session);

        // 既にカートに入っている商品の場合は数量を加算する
        for (CartItem item : cart) {

            if (item.getProductId() == productId) {

                item.setQuantity(item.getQuantity() + quantity);

                return;

            }

        }

        // カートにない商品を新規追加する
        CartItem newItem = new CartItem();

        newItem.setProductId(product.getProductId());
        newItem.setProductName(product.getProductName());
        newItem.setPrice(product.getPrice());
        newItem.setImage(product.getImage());
        newItem.setQuantity(quantity);

        cart.add(newItem);

    }


    // ③ 合計金額の計算

    @Override
    public int getTotalAmount(HttpSession session) {

        // カート内の商品情報を取得する
        List<CartItem> cart = getCart(session);

        // 合計金額の初期値を設定する
        int total = 0;

        // 商品ごとの小計を加算する
        for (CartItem item : cart) {

            total += item.getSubtotal();

        }

        return total;

    }


    // ④ 数量の変更

    @Override
    public void updateQuantity(
            int productId, int quantity, HttpSession session) {

        // 数量が0以下の場合は処理を終了する
        if (quantity <= 0) {
            return;
        }

        // カート情報を取得する
        List<CartItem> cart = getCart(session);

        // 対象の商品を探す
        for (CartItem item : cart) {

            if (item.getProductId() == productId) {

                // 指定された数量に変更する
                item.setQuantity(quantity);

                return;

            }

        }

    }


    // ⑤ 商品の削除

    @Override
    public void removeItem(int productId, HttpSession session) {

        // カート情報を取得する
        List<CartItem> cart = getCart(session);

        // 商品IDが一致する商品を削除する
        cart.removeIf(item -> item.getProductId() == productId);

    }

}
