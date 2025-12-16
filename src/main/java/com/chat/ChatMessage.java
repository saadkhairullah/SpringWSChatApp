package com.chat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
    @Builder
    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
public class ChatMessage {

    private String content;
    private String sender;
    private MessageType type;

    public String getContent() {
        return content;
    }

    public String getSender() {
        return sender;
    }

    public MessageType getType() {
        return type;
    }
}