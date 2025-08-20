package com.example.rxchange_rate;

import com.example.rxchange_rate.model.CodeEnum;
import com.example.rxchange_rate.services.ClientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RxchangeRateApplication {

    public static void main(String[] args) {
        SpringApplication.run(RxchangeRateApplication.class, args);
    }

    @Bean
    public CommandLineRunner init(ClientService clientService) {
        return args -> {
            System.out.println("Aplication started");
            clientService.save("admin", "1");
        };
    }

}
