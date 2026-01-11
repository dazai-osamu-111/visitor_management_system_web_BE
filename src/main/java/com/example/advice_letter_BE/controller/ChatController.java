package com.example.advice_letter_BE.controller;

import com.example.advice_letter_BE.model.*;
import com.example.advice_letter_BE.repository.*;
import com.example.advice_letter_BE.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired private ConversationRepository conversationRepo;
    @Autowired private MessageRepository messageRepo;
    @Autowired private FileStorageService fileService;
    @Autowired private SimpMessagingTemplate messagingTemplate;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/create")
    public Conversation createConversation(@RequestParam String password, @RequestParam String unitName) {
        Conversation conv = new Conversation();
        conv.setPasswordHash(passwordEncoder.encode(password));
        conv.setUnitName(unitName);
        return conversationRepo.save(conv);
    }

    @PostMapping("/login")
    public boolean login(@RequestParam UUID conversationId, @RequestParam String password) {
        Conversation conv = conversationRepo.findById(conversationId).orElse(null);
        return conv != null && passwordEncoder.matches(password, conv.getPasswordHash());
    }

    @PostMapping("/audio")
    public Message uploadAudio(@RequestParam("file") MultipartFile file,
                               @RequestParam UUID conversationId,
                               @RequestParam String sender) {
        String fileUrl = fileService.store(file);
        
        Message msg = new Message();
        msg.setConversationId(conversationId);
        msg.setSender(Message.SenderType.valueOf(sender));
        msg.setType(Message.MessageType.AUDIO);
        msg.setContent(fileUrl);
        msg.setTimestamp(LocalDateTime.now());
        
        Message saved = messageRepo.save(msg);
        messagingTemplate.convertAndSend("/topic/chat/" + conversationId, saved);
        return saved;
    }

    @GetMapping("/history/{id}")
    public List<Message> getHistory(@PathVariable UUID id) {
        return messageRepo.findByConversationIdOrderByTimestampAsc(id);
    }

    @MessageMapping("/sendMessage/{conversationId}")
    public void sendMessage(@DestinationVariable UUID conversationId, @Payload Message message) {
        message.setConversationId(conversationId);
        message.setTimestamp(LocalDateTime.now());
        Message saved = messageRepo.save(message);
        messagingTemplate.convertAndSend("/topic/chat/" + conversationId, saved);
    }
}