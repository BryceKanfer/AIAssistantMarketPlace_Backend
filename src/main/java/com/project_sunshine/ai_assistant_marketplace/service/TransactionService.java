package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.dto.request.TransactionRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.TransactionResponseDto;
import com.project_sunshine.ai_assistant_marketplace.data.entity.Transaction;
import com.project_sunshine.ai_assistant_marketplace.data.repository.AiAssistantRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.TransactionRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.UserRepository;
import com.project_sunshine.ai_assistant_marketplace.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

@Transactional
@Service
@RequiredArgsConstructor
public class TransactionService {
    private static final Logger logger = LoggerFactory.getLogger(TransactionService.class);

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final AiAssistantRepository aiAssistantRepository;
    private final EmailService emailService;

    public TransactionResponseDto createTransaction(TransactionRequestDto transactionRequestDTO){
        var transaction = new Transaction();
        updateTransactionFromDto(transaction,transactionRequestDTO);

        // Save transaction first
        Transaction savedTransaction = transactionRepository.save(transaction);

        // Send emails after successful save
        try {
            emailService.sendPurchaseConfirmation(savedTransaction.getBuyer(), savedTransaction.getAssistant().getName(), savedTransaction.getPaymentId(), savedTransaction.getPrice().toString());
            emailService.sendSaleNotification(savedTransaction.getSeller(), savedTransaction.getAssistant().getName(), savedTransaction.getBuyer().getFirstName(), savedTransaction.getPrice().toString());
        } catch (Exception e) {
            logger.error("Failed to send email notifications for transaction ID: {}, Payment ID: {}. Error: {}",
                    savedTransaction.getId(),
                    savedTransaction.getPaymentId(),
                    e.getMessage(),
                    e);
            logger.warn("Transaction was saved successfully but email notifications failed. " +
                            "Buyer: {}, Seller: {}, Assistant: {}, Amount: {}",
                    savedTransaction.getBuyer().getEmail(),
                    savedTransaction.getSeller().getEmail(),
                    savedTransaction.getAssistant().getName(),
                    savedTransaction.getPrice());
        }

        return new TransactionResponseDto(savedTransaction);
    }

    public TransactionResponseDto updateTransaction(Long id, TransactionRequestDto transactionRequestDto) {
        var transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction",id));
        updateTransactionFromDto(transaction,transactionRequestDto);
        transactionRepository.save(transaction);
        return new TransactionResponseDto(transaction);
    }

    public TransactionResponseDto getTransactionById(Long id) {
        return new TransactionResponseDto(transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction",id)));
    }

    public void deleteTransaction(Long id) {
        var transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction",id));
        transactionRepository.delete(transaction);
    }

    private void updateTransactionFromDto(Transaction transaction, TransactionRequestDto transactionRequestDto){
        var buyer = userRepository.findById(transactionRequestDto.getBuyerId())
                .orElseThrow(() -> new ResourceNotFoundException("User", transactionRequestDto.getBuyerId()));
        transaction.setBuyer(buyer);
        if (buyer.getPurchases() == null) {
            buyer.setPurchases(new ArrayList<>());
        }
        if (!buyer.getPurchases().contains(transaction)) {
            buyer.getPurchases().add(transaction);
        }

        var seller = userRepository.findById(transactionRequestDto.getSellerId())
                .orElseThrow(() -> new ResourceNotFoundException("User", transactionRequestDto.getSellerId()));
        transaction.setSeller(seller);
        if (seller.getSales() == null) {
            seller.setSales(new ArrayList<>());
        }
        if (!seller.getSales().contains(transaction)) {
            seller.getSales().add(transaction);
        }

        var assistant = aiAssistantRepository.findById(transactionRequestDto.getAssistantId())
                .orElseThrow(() -> new ResourceNotFoundException("AiAssistant", transactionRequestDto.getAssistantId()));
        transaction.setAssistant(assistant);
        if (assistant.getTransactions() == null) {
            assistant.setTransactions(new ArrayList<>());
        }
        if (!assistant.getTransactions().contains(transaction)) {
            assistant.getTransactions().add(transaction);
        }
        transaction.setPrice(transactionRequestDto.getPrice());
        transaction.setDate(transactionRequestDto.getDate());
        transaction.setPaymentId(transactionRequestDto.getPaymentId());
        transaction.setPaymentStatus(transactionRequestDto.getPaymentStatus());
        transaction.setPaymentType(transactionRequestDto.getPaymentType());
    }
}
