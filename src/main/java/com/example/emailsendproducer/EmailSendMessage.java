package com.example.emailsendproducer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class EmailSendMessage {
    private String from;
    private String to;
    private String subject;
    private String body;

    public static EmailSendMessage fromJson(String json){
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(json, EmailSendMessage.class);
        } catch (JacksonException e){
            throw new RuntimeException("Json 역직렬화 실패");
        }
    }
}
