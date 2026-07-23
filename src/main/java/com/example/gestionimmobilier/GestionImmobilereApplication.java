package com.example.gestionimmobilier;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class GestionImmobilereApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionImmobilereApplication.class, args);
    }

    @Bean
    public CommandLineRunner generateValidHash() {
        return args -> {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            String hash = encoder.encode("admin123");
            
            System.out.println("=========================================");
            System.out.println("HASH COMPLET POUR 'admin123' :");
            System.out.println(hash);
            System.out.println("Longueur : " + hash.length() + " caractères");
            System.out.println("=========================================");
        };
    }
}