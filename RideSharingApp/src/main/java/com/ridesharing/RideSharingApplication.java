package com.ridesharing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Spring Boot application entry point for Ride Sharing System.
 */
@SpringBootApplication
@EnableCaching
@EnableKafka
@EnableAsync
public class RideSharingApplication {

    public static void main(String[] args) {
        SpringApplication.run(RideSharingApplication.class, args);
    }
}
