package com.example.advice_letter_BE.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private UUID conversationId;
    
    @Enumerated(EnumType.STRING)
    private SenderType sender; 
    
    @Enumerated(EnumType.STRING)
    private MessageType type;  

    @Column(columnDefinition = "TEXT")
    private String content; 

    private LocalDateTime timestamp;

    public enum SenderType { SOLDIER, COMMANDER }
    public enum MessageType { TEXT, AUDIO }
}