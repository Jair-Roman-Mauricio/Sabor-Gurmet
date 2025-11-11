package com.example.saborgourmet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableAspectJAutoProxy
@EnableMethodSecurity(prePostEnabled = true)
public class SaborgourmetApplication {

    public static void main(String[] args) {
        SpringApplication.run(SaborgourmetApplication.class, args);
    }

}
