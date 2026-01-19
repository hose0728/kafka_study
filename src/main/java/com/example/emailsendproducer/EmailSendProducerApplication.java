package com.example.emailsendproducer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
public class EmailSendProducerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmailSendProducerApplication.class, args);
    }

}
