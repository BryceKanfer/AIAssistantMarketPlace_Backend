package com.project_sunshine.ai_assistant_marketplace.controller;

import com.project_sunshine.ai_assistant_marketplace.dto.request.CartRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.CartResponseDto;
import com.project_sunshine.ai_assistant_marketplace.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RequiredArgsConstructor
@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    @PostMapping
    public ResponseEntity<CartResponseDto> createCart(@RequestBody CartRequestDto cartRequestDto) {
        CartResponseDto responseDTO=cartService.createCart(cartRequestDto);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(responseDTO.id())
                .toUri();
        return ResponseEntity.created(uri).body(responseDTO);
    }

    @GetMapping("/{id}")
    public CartResponseDto getCart(@PathVariable Long id) {
        return cartService.getCartById(id);
    }

    @GetMapping
    public Page<CartResponseDto> getAllCarts(@PageableDefault(size = 20) Pageable pageable) {
        return cartService.getAllCarts(pageable);
    }

    @PutMapping("/{id}")
    public CartResponseDto updateCart(@PathVariable Long id, @RequestBody CartRequestDto cartRequestDto) {
        return cartService.updateCart(id,cartRequestDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCart(@PathVariable Long id) {
        cartService.deleteCart(id);
        return ResponseEntity.noContent().build();
    }
}