package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.data.entity.Transaction;
import com.project_sunshine.ai_assistant_marketplace.data.repository.AiAssistantRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.UserRepository;
import com.project_sunshine.ai_assistant_marketplace.dto.request.TransactionRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.CartResponseDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.TransactionResponseDto;
import com.project_sunshine.ai_assistant_marketplace.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CheckOutService {
    private final TransactionService transactionService;
    private final EmailService emailService;
    private final UserRepository userRepository;
    private final AiAssistantRepository aiAssistantRepository;

    public List<TransactionResponseDto> checkOut(CartResponseDto cartResponseDto) {
        List<TransactionResponseDto> transactions= new ArrayList<>();
        var user = userRepository.findById(cartResponseDto.userID())
                .orElseThrow(() -> new ResourceNotFoundException("user",cartResponseDto.userID()));
        for(Long id:cartResponseDto.assistantIDList()){
            var assistant = aiAssistantRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("AiAssistant",id));
            TransactionResponseDto transactionResponseDto = transactionService.createTransaction(
                    new TransactionRequestDto(
                            cartResponseDto.userID(),
                            assistant.getSeller().getId(),
                            assistant.getId(),
                            assistant.getPrice(),
                            LocalDateTime.now(),
                            "id",// from stripe
                            Transaction.PaymentStatus.COMPLETED,
                            Transaction.PaymentType.ONETIME
                    )
            );
            transactions.add(transactionResponseDto);
            emailService.sendPurchaseConfirmation(user,assistant.getName(),"id",assistant.getPrice().toString());
        }
        return transactions;
    }
}
