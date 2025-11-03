package com.mumbaiE_com.Controller;

import com.mumbaiE_com.Service.CartService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<?> addTocart(@RequestParam Long id,
                                       @RequestParam int quantity,
                                       @AuthenticationPrincipal UserDetails userDetails){
        try {
            return ResponseEntity.ok(cartService.addToCart(id, quantity, userDetails.getUsername()));
        } catch (IllegalArgumentException | EntityNotFoundException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }


    @PostMapping("/remove")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<?> removeFromCart(@RequestParam Long id,
                                            @RequestParam int quantity,
                                            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(cartService.removeFromCart(id, quantity, userDetails.getUsername()));
        } catch (IllegalArgumentException | EntityNotFoundException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/view")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<?> viewCart(@AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(cartService.viewCart(userDetails.getUsername()));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/count")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<?> getCartCount(@AuthenticationPrincipal UserDetails userDetails) {
        try {
            int count = cartService.getCartItemCount(userDetails.getUsername());
            return ResponseEntity.ok(Map.of("count", count));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/updateQuantity")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<?> updateCartQuantity(@RequestParam Long id,
                                                @RequestParam int quantity,
                                                @AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(cartService.updateCartQuantity(id, quantity, userDetails.getUsername()));
        } catch (IllegalArgumentException | EntityNotFoundException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
