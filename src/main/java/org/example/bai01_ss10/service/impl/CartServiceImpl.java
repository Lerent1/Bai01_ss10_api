package org.example.bai01_ss10.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.example.bai01_ss10.dto.CartItemDTO;
import org.example.bai01_ss10.entity.CartItem;
import org.example.bai01_ss10.service.CartService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Slf4j
public class CartServiceImpl implements CartService {
    private final List<CartItem> cartItems = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public CartItem addToCart(CartItemDTO request) {

        log.info(
                "Add to cart request: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        CartItem existingItem = cartItems.stream()
                .filter(item ->
                        item.getUserId().equals(request.getUserId())
                                && item.getProductId().equals(request.getProductId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + request.getQuantity());

            log.info(
                    "Updated quantity. userId={}, productId={}, newQuantity={}",
                    existingItem.getUserId(),
                    existingItem.getProductId(),
                    existingItem.getQuantity()
            );

            return existingItem;
        }

        CartItem newItem = new CartItem(
                idGenerator.getAndIncrement(),
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        cartItems.add(newItem);

        log.info(
                "Created new cart item. id={}, userId={}, productId={}",
                newItem.getId(),
                newItem.getUserId(),
                newItem.getProductId()
        );

        return newItem;
    }

    @Override
    public List<CartItem> getCartByUser(String userId) {
        log.info("Get cart by userId={}", userId);

        return cartItems.stream()
                .filter(item -> item.getUserId().equals(userId))
                .toList();
    }

    @Override
    public List<CartItem> findAll() {
        return cartItems;
    }

    @Override
    public CartItem findById(Long id) {
        return cartItems.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy CartItem"));
    }

    @Override
    public CartItem update(Long id, CartItemDTO request) {
        CartItem item = findById(id);

        item.setUserId(request.getUserId());
        item.setProductId(request.getProductId());
        item.setQuantity(request.getQuantity());

        log.info("Updated CartItem id={}", id);

        return item;
    }

    @Override
    public void delete(Long id) {
        cartItems.removeIf(item -> item.getId().equals(id));
        log.info("Deleted CartItem id={}", id);
    }
}
