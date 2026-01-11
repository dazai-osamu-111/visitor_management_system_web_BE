package com.example.advice_letter_BE.repository;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.advice_letter_BE.model.Conversation;
public interface ConversationRepository extends JpaRepository<Conversation, UUID> {}