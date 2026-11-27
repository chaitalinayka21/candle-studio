package com.example.candle;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CandleApplication {

    private static final Logger log =
            LoggerFactory.getLogger(CandleApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(CandleApplication.class, args);
        log.info("Artisan Candle Studio running locally at http://localhost:8080");
    }
}