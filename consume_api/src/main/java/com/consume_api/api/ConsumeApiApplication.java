package com.consume_api.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;

@SpringBootApplication(exclude = {
        KafkaAutoConfiguration.class
})
public class ConsumeApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(ConsumeApiApplication.class, args);
    }
}
