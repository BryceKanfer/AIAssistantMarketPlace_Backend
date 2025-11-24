package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.data.entity.*;
import com.project_sunshine.ai_assistant_marketplace.data.repository.*;
import com.project_sunshine.ai_assistant_marketplace.dto.request.AiAssistantRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.AiAssistantResponseDto;
import com.project_sunshine.ai_assistant_marketplace.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class AiAssistantService {
    private final AiAssistantRepository aiAssistantRepository;
    private final UserRepository userRepository;
    private final RatingRepository ratingRepository;
    private final ReportRepository reportRepository;
    private final TransactionRepository transactionRepository;
    private final EmailService emailService;


    public AiAssistantResponseDto createAiAssistant(AiAssistantRequestDto aiAssistantRequestDto) {
        var aiAssistant = new AiAssistant();
        updateAiAssistantFromDto(aiAssistant, aiAssistantRequestDto);
        emailService.sendApprovalNotification(aiAssistant.getSeller(), aiAssistant.getName(), false, "Your assistant is pending approval.");
        return new AiAssistantResponseDto(aiAssistantRepository.save(aiAssistant));
    }

    public AiAssistantResponseDto getAiAssistantById(Long id) {
        return new AiAssistantResponseDto(aiAssistantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assistant", id)));
    }

    public Page<AiAssistantResponseDto> getAllAiAssistants(Pageable pageable) {
        return aiAssistantRepository.findAll(pageable)
                .map(AiAssistantResponseDto::new);
    }

    public AiAssistantResponseDto updateAiAssistant(Long id, AiAssistantRequestDto aiAssistantRequestDto) {
        var aiAssistant= aiAssistantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AiAssistant", id));
        updateAiAssistantFromDto(aiAssistant,aiAssistantRequestDto);
        return new AiAssistantResponseDto(aiAssistantRepository.save(aiAssistant));
    }

    public void deleteAiAssistant(Long id) {
        var aiAssistant= aiAssistantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assistant", id));
        aiAssistantRepository.delete(aiAssistant);
    }

    private void updateAiAssistantFromDto(AiAssistant assistant, AiAssistantRequestDto aiAssistantRequestDto) {
        assistant.setName(aiAssistantRequestDto.getName());
        assistant.setFileName(aiAssistantRequestDto.getFileName());
        assistant.setDate(aiAssistantRequestDto.getDate());
        assistant.setPurchases(aiAssistantRequestDto.getPurchases());
        assistant.setDescription(aiAssistantRequestDto.getDescription());
        assistant.setPrice(aiAssistantRequestDto.getPrice());

        // seller (AiAssistant <-> User)
        User seller = userRepository.findById(aiAssistantRequestDto.getSellerId())
                .orElseThrow(() -> new ResourceNotFoundException("Seller",aiAssistantRequestDto.getSellerId()));
        assistant.setSeller(seller);
        if (seller.getListedAgents() == null || !seller.getListedAgents().contains(assistant)) {
            if(seller.getListedAgents()==null){
                seller.setListedAgents(new ArrayList<>(List.of(assistant)));
            }
            else{
                seller.getListedAgents().add(assistant);
            }
        }

        // ratingList (AiAssistant <-> Rating)
        List<Rating> ratings = aiAssistantRequestDto.getRatingIDList()
                .stream()
                .map(id->ratingRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Rating",id)))
                .toList();
        assistant.setRatingList(ratings);
        for (Rating r : ratings) {
            if (r.getAssistant() != assistant) {
                r.setAssistant(assistant);
            }
        }

        assistant.setAvgRating(aiAssistantRequestDto.getAvgRating());
        // reportList (AiAssistant <-> Report)
        List<Report> reports = aiAssistantRequestDto.getReportIdList()
                .stream()
                .map(id->reportRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Report",id)))
                .toList();
        assistant.setReportList(reports);
        for (Report report : reports) {
            if (report.getAssistant() != assistant) {
                report.setAssistant(assistant);
            }
        }

        assistant.setCategories(aiAssistantRequestDto.getCategories());
        assistant.setStatus(aiAssistantRequestDto.getStatus());

        // transactions (AiAssistant <-> Transaction)
        List<Transaction> transactions = aiAssistantRequestDto.getTransactionIdList()
                .stream()
                .map(id->transactionRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Transaction",id)))
                .toList();
        assistant.setTransactions(transactions);
        for (Transaction t : transactions) {
            if (t.getAssistant() != assistant) {
                t.setAssistant(assistant);
            }
        }

        // subscribers (AiAssistant <-> User)
        List<User> subscribers = aiAssistantRequestDto.getSubscriberIdList()
                .stream()
                .map(id->userRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("User",id)))
                .toList();
        assistant.setSubscribers(subscribers);
        for (User u : subscribers) {
            if (u.getSubscriptions() == null || !u.getSubscriptions().contains(assistant)) {
                if (u.getSubscriptions() == null) {
                    u.setSubscriptions(new ArrayList<>(List.of(assistant)));
                } else {
                    u.getSubscriptions().add(assistant);
                }
            }
        }
    }



}
