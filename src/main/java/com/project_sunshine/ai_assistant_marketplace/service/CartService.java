package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.dto.request.CartRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.CartResponseDto;
import com.project_sunshine.ai_assistant_marketplace.data.entity.Cart;
import com.project_sunshine.ai_assistant_marketplace.data.repository.AiAssistantRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.CartRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.UserRepository;
import com.project_sunshine.ai_assistant_marketplace.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final AiAssistantRepository aiAssistantRepository;

    public CartResponseDto createCart(CartRequestDto cartRequestDto) {
        var cart= new Cart();
        updateCartFromDto(cart, cartRequestDto);
        return new CartResponseDto(cartRepository.save(cart));
    }

    public CartResponseDto getCartById(Long id) {
        return new CartResponseDto(cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart",id)));
    }

    public Page<CartResponseDto> getAllCarts(Pageable pageable) {
        return cartRepository.findAll(pageable)
                .map(CartResponseDto::new);
    }

    public CartResponseDto updateCart(Long id, CartRequestDto cartRequestDto) {
        var cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart",id));
        updateCartFromDto(cart,cartRequestDto);
        cartRepository.save(cart);
        return new CartResponseDto(cart);
    }

    public void deleteCart(Long id) {
        var cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart",id));
        cartRepository.delete(cart);
    }

    private void updateCartFromDto(Cart cart, CartRequestDto cartRequestDto) {
        cart.setItemAmount(cartRequestDto.getAssistantIds().size());
        var user = userRepository.findById(cartRequestDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User",cartRequestDto.getUserId()));
        cart.setUser(user);
        if (user.getCart() != cart) {
            user.setCart(cart);
        }
        cart.setAssistants(cartRequestDto.getAssistantIds()
                .stream()
                .map(id -> aiAssistantRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Assistant",id)))
                .toList());
        cart.setTotal(cartRequestDto.getTotal());
    }
}
