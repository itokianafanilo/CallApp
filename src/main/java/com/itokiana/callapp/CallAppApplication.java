package com.itokiana.callapp;

import com.itokiana.callapp.user.User;
import com.itokiana.callapp.user.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CallAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(CallAppApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(
            UserService service
    ) {
        return args -> {
            service.register(User.builder()
                    .username("Fanilo")
                    .email("itokianafanilo@gmail.com")
                    .password("123")
                    .build());

            service.register(User.builder()
                    .username("Tod")
                    .email("aristod@gmail.com")
                    .password("123")
                    .build());

            service.register(User.builder()
                    .username("Hermann")
                    .email("hermann@mail.com")
                    .password("123")
                    .build());
        };
    }

}
