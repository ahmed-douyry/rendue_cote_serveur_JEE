package com.example.produits;

import com.example.produits.entities.Product;
import com.example.produits.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.web.servlet.SecurityFilterAutoConfiguration;
import org.springframework.boot.security.autoconfigure.web.servlet.ServletWebSecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;

//@SpringBootApplication(exclude = {
//        ServletWebSecurityAutoConfiguration.class,
//        SecurityFilterAutoConfiguration.class
//})
@SpringBootApplication
public class ProduitsApplication {


    public static void main(String[] args) {
        SpringApplication.run(ProduitsApplication.class, args);
    }
    @Bean
    CommandLineRunner start(ProductRepository productRepository){
        return args -> {
            productRepository.save(Product.builder()
                    .name("Computer")
                    .price(6500)
                    .quantity(5)
                    .build());
                productRepository.save(Product.builder()
                        .name("Printer")
                        .price(1200)
                        .quantity(10)
                        .build());
                productRepository.save(Product.builder()
                        .name("Smartphone")
                        .price(5000)
                        .quantity(15)
                        .build());
                productRepository.findAll().forEach(System.out::println);

        };
    }

}
