package com.Steam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SteamApplication {
    public static void main(String[] args) {
        SpringApplication.run(SteamApplication.class,args);
        System.out.println("✓ Steamcito Application iniciada correctamente");
    }
}