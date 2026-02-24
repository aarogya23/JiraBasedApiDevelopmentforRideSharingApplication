package com.RideSharing.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.RideSharing.model.Message;
import com.RideSharing.repository.MessageRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageRepository messageRepository;

    @PostMapping("/send")
    public Message send(@RequestBody Map<String, String> request) {

        Message message = Message.builder()
                .sender(request.get("sender"))
                .receiver(request.get("receiver"))
                .content(request.get("content"))
                .timestamp(LocalDateTime.now())
                .build();

        return messageRepository.save(message);
    }

    @GetMapping("/conversation")
    public List<Message> getConversation(
            @RequestParam String user1,
            @RequestParam String user2) {

        return messageRepository
                .findBySenderAndReceiverOrReceiverAndSenderOrderByTimestampAsc(
                        user1, user2,
                        user2, user1);
    }
}
