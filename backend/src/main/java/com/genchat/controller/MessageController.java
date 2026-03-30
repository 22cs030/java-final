package com.genchat.controller;

import com.genchat.dto.MessageRequest;
import com.genchat.model.Message;
import com.genchat.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    @PostMapping
    public ResponseEntity<Message> sendMessage(@Valid @RequestBody MessageRequest request, Principal principal) {
        // principal.getName() extracts the username populated by
        // JwtAuthenticationFilter
        Message message = messageService.sendMessage(principal.getName(), request.getContent());
        return ResponseEntity.ok(message);
    }

    @GetMapping
    public ResponseEntity<List<Message>> getAllMessages() {
        return ResponseEntity.ok(messageService.getAllMessages());
    }
}
