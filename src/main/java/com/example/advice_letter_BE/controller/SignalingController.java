package com.example.advice_letter_BE.controller;

import com.example.advice_letter_BE.dto.CallSignal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class SignalingController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/call")
    public void handleSignaling(@Payload CallSignal signal) {
        // Chuyển tiếp tín hiệu gọi điện WebRTC
        messagingTemplate.convertAndSend("/topic/call/" + signal.getReceiverId(), signal);
    }
}