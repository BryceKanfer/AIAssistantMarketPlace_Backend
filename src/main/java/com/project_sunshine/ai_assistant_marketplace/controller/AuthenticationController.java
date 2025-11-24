package com.project_sunshine.ai_assistant_marketplace.controller;

import com.project_sunshine.ai_assistant_marketplace.dto.request.UserRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.request.authentication.AuthenticationRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.AuthenticationResponseDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.UserResponseDto;
import com.project_sunshine.ai_assistant_marketplace.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RequestMapping
@RestController
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(@RequestBody UserRequestDto userRequestDto) {
        UserResponseDto responseDTO=authenticationService.registerNewUser(userRequestDto);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(responseDTO.userID())
                .toUri();
        return ResponseEntity.created(uri).body(responseDTO);
    }

    @PutMapping("/login")
    public AuthenticationResponseDto authenticateUser(@RequestBody AuthenticationRequestDto authenticationRequestDto) {
        return  authenticationService.authenticateUser(authenticationRequestDto);
    }




}
