package com.genchat.service;

import com.genchat.model.Message;
import com.genchat.model.User;
import com.genchat.repository.MessageRepository;
import com.genchat.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class MessageServiceTest {

    @Mock
    private MessageRepository messageRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private MessageService messageService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void sendMessage_Success() {
        User mockUser = new User(1L, "testuser", "password");
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));

        Message mockMessage = new Message();
        mockMessage.setContent("Hello World");
        mockMessage.setSender(mockUser);
        when(messageRepository.save(any(Message.class))).thenReturn(mockMessage);

        Message result = messageService.sendMessage("testuser", "Hello World");

        assertNotNull(result);
        assertEquals("Hello World", result.getContent());
        assertEquals("testuser", result.getSender().getUsername());
        verify(messageRepository).save(any(Message.class));
    }

    @Test
    void sendMessage_UserNotFound_ThrowsException() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> messageService.sendMessage("testuser", "Hello"));
        verify(messageRepository, never()).save(any(Message.class));
    }
}
