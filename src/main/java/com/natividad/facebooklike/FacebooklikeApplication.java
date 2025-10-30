package com.natividad.facebooklike;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class FacebooklikeApplication {

    public static void main(String[] args) {
        SpringApplication.run(FacebooklikeApplication.class, args);
    }
}
