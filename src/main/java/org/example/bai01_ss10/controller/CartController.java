package org.example.bai01_ss10.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai01_ss10.dto.CartItemDTO;
import org.example.bai01_ss10.entity.CartItem;
import org.example.bai01_ss10.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {
    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@Valid @RequestBody CartItemDTO request) {

        log.info(
                "POST /api/cart/add called with userId={}",
                request.getUserId()
        );

        return ResponseEntity.ok(cartService.addToCart(request));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable String userId) {
        log.info("GET /api/cart/{} called", userId);
        return ResponseEntity.ok(cartService.getCartByUser(userId));
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> findAll() {
        return ResponseEntity.ok(cartService.findAll());
    }

    @GetMapping("/item/{id}")
    public ResponseEntity<CartItem> findById(@PathVariable Long id) {
        return ResponseEntity.ok(cartService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartItem> update(
            @PathVariable Long id,
            @Valid @RequestBody CartItemDTO request
    ) {
        return ResponseEntity.ok(cartService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        cartService.delete(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}
