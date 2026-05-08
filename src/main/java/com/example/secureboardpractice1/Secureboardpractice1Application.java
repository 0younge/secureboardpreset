package com.example.secureboardpractice1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class Secureboardpractice1Application {

    public static void main(String[] args) {
        SpringApplication.run(Secureboardpractice1Application.class, args);
    }

}
