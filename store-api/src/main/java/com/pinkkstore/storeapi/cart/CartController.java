package com.pinkkstore.storeapi.cart;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/carts")
public class CartController {
    private final CartService cartService;
    
    @GetMapping
    public ResponseEntity<CartDto> getCart(Authentication authentication) {
        var cart = cartService.getCartDto(authentication);
        return ResponseEntity.ok(cart);
    }
    
    @PutMapping
    public ResponseEntity<CartDto> updateCart(@RequestBody CartRequest cartRequest, Authentication authentication) {
//        Authentication authentication.getContext().getAuthentication();
        
        JwtAuthenticationToken jwtAuth = (JwtAuthenticationToken) authentication;
        Jwt jwt = jwtAuth.getToken();
        
        System.out.println("this is jwet: " + jwt.getTokenValue());
        System.out.println("this is claims: " + jwt.getClaims());
        var updatedCart = cartService.updateCart(cartRequest, authentication);
        return ResponseEntity.ok(updatedCart);
    }
    
}
