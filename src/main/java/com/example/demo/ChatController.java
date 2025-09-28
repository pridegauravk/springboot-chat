package com.example.demo;

import com.example.demo.ChatMessage;
import com.example.demo.Group;
import com.example.demo.Message;
import com.example.demo.GroupRepository;
import com.example.demo.MessageRepository;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.time.Instant;
import java.util.Optional;

@Controller
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final MessageRepository messageRepository;
    private final GroupRepository groupRepository;

    public ChatController(SimpMessagingTemplate messagingTemplate,
                          MessageRepository messageRepository,
                          GroupRepository groupRepository) {
        this.messagingTemplate = messagingTemplate;
        this.messageRepository = messageRepository;
        this.groupRepository = groupRepository;
    }

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(ChatMessage chatMessage) {
        // Save message to H2
        Optional<Group> groupOpt = groupRepository.findById(chatMessage.getGroupId());
        if(groupOpt.isPresent()) {
        	Message message = new Message();
            message.setContent(chatMessage.getContent());
            message.setSender(chatMessage.getSender());
            message.setTimestamp(Instant.now());
            message.setGroup(groupOpt.get());
            messageRepository.save(message);

            // Broadcast message to all subscribers
            messagingTemplate.convertAndSend("/topic/group/" + chatMessage.getGroupId(), chatMessage);
        }
    }
}