package com.example.emailsendproducer.consumer;

import com.example.emailsendproducer.EmailSendMessage;
import org.springframework.kafka.annotation.BackOff;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.stereotype.Service;

@Service
public class EmailSendConsumer {

    @KafkaListener(topics = "email.send", groupId = "email-send-group")
    @RetryableTopic(attempts = "5", backOff = @BackOff(delay = 1000, multiplier = 2),
    dltTopicSuffix = ".dlt")
    public void consume(String message){
        System.out.println("Kafka로부터 받아온 메시지 : " + message);

        EmailSendMessage emailSendMessage = EmailSendMessage.fromJson(message);

        if(emailSendMessage.getTo().equals("fail@naver.com")){
            System.out.println("잘못된 이메일 주소로 인해 발송 실패");
            throw new RuntimeException("잘못된 이메일 주소로 인해 발송 실패");
        }

        //이메일 발송 로직 생략

        System.out.println("이메일 발송 완료");
    }
    @DltHandler
    public void handleDlt(String message) {
        System.out.println("DLT로 이동된 메시지: " + message);
        // 실패한 메시지 로깅, DB 저장 등의 처리
    }
}
