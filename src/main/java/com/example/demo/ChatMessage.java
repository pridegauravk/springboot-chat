package com.example.demo;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessage {
    private String sender;
    private String content;
    private Long groupId;
    
    public ChatMessage() {}

    public ChatMessage(String sender, String content, Long groupId) {
        this.sender = sender;
        this.content = content;
        this.groupId = groupId;
    }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Long getGroupId() { return groupId; }
    public void setGroupId(Long groupId) { this.groupId = groupId; }
    
    
    
    
    
    
    
    
    
    
    
}
