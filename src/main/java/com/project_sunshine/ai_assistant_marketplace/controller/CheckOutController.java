package com.project_sunshine.ai_assistant_marketplace.controller;

import com.project_sunshine.ai_assistant_marketplace.dto.response.CartResponseDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.TransactionResponseDto;
import com.project_sunshine.ai_assistant_marketplace.service.CheckOutService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/check-out")
public class CheckOutController {
    private final CheckOutService checkOutService;

    @PostMapping
    public List<TransactionResponseDto> checkOut(@RequestBody CartResponseDto cartResponseDto) {
        return checkOutService.checkOut(cartResponseDto);
    }
}
