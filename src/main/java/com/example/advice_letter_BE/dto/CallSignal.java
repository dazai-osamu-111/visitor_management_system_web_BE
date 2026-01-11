package com.example.advice_letter_BE.dto;

import lombok.Data;

@Data
public class CallSignal {
    private String type; // OFFER, ANSWER, ICE_CANDIDATE
    private String sdp;
    private Object candidate;
    private String senderId;   
    private String receiverId; 
}