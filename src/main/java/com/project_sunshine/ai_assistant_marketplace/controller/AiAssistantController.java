package com.project_sunshine.ai_assistant_marketplace.controller;

import com.project_sunshine.ai_assistant_marketplace.dto.request.AiAssistantRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.AiAssistantResponseDto;
import com.project_sunshine.ai_assistant_marketplace.service.AiAssistantService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RequiredArgsConstructor
@RestController
@RequestMapping("/ai_assistant")
public class AiAssistantController {
    private final AiAssistantService aiAssistantService;

    @PostMapping
    public ResponseEntity<AiAssistantResponseDto> createAiAssistant(@RequestBody AiAssistantRequestDto aiAssistantRequestDto) {
        AiAssistantResponseDto responseDTO=aiAssistantService.createAiAssistant(aiAssistantRequestDto);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(responseDTO.id())
                .toUri();
        return ResponseEntity.created(uri).body(responseDTO);
    }

    @GetMapping("/{id}")
    public AiAssistantResponseDto getAiAssistantById(@PathVariable Long id) {
        return aiAssistantService.getAiAssistantById(id);
    }

    @GetMapping
    public Page<AiAssistantResponseDto> getAllAiAssistants(@PageableDefault(size=20) Pageable pageable) {
        return aiAssistantService.getAllAiAssistants(pageable);
    }

    @PutMapping("/{id}")
    public AiAssistantResponseDto updateAiAssistant(@PathVariable Long id, @RequestBody AiAssistantRequestDto aiAssistantRequestDto) {
        return aiAssistantService.updateAiAssistant(id, aiAssistantRequestDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAiAssistant(@PathVariable Long id) {
        aiAssistantService.deleteAiAssistant(id);
        return ResponseEntity.noContent().build();
    }
}
