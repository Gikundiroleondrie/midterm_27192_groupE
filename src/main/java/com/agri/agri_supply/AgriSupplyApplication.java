package com.agri.agri_supply;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.agri")
@EnableJpaRepositories(basePackages = "com.agri.agri_supply.repository")
public class AgriSupplyApplication {

    public static void main(String[] args) {
        SpringApplication.run(AgriSupplyApplication.class, args);
    }
}