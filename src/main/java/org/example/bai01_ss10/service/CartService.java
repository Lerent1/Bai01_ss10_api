package org.example.bai01_ss10.service;

import org.example.bai01_ss10.dto.CartItemDTO;
import org.example.bai01_ss10.entity.CartItem;

import java.util.List;

public interface CartService {
    CartItem addToCart(CartItemDTO request);

    List<CartItem> getCartByUser(String userId);

    List<CartItem> findAll();

    CartItem findById(Long id);

    CartItem update(Long id, CartItemDTO request);

    void delete(Long id);
}