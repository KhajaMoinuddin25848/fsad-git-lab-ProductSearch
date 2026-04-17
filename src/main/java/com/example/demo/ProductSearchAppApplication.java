package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class ProductSearchAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductSearchAppApplication.class, args);
    }

    @Bean
    CommandLineRunner loadData(ProductRepository repo) {
        return args -> {
            repo.save(new Product("iPhone", "Electronics", 80000));
            repo.save(new Product("Laptop", "Electronics", 60000));
            repo.save(new Product("Shoes", "Fashion", 3000));
            repo.save(new Product("Watch", "Fashion", 5000));
            repo.save(new Product("Chair", "Furniture", 7000));
        };
    }
}