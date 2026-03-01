package com.uacademy.demo.config;

import com.uacademy.demo.entity.Category;
import com.uacademy.demo.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Autowired
    private CategoryRepository categoryRepository;

    @Bean
    public CommandLineRunner initializeData() {
        return args -> {
            // Initialize categories if they don't exist
            if (categoryRepository.count() == 0) {
                categoryRepository.save(new Category("Programming"));
                categoryRepository.save(new Category("Mathematics"));
                categoryRepository.save(new Category("Web Development"));
                categoryRepository.save(new Category("Mobile Development"));
                categoryRepository.save(new Category("Data Science"));
                categoryRepository.save(new Category("Graphic Design"));
                categoryRepository.save(new Category("Business"));
                categoryRepository.save(new Category("Language Learning"));
                
                System.out.println("Initial categories created successfully!");
            }
        };
    }
}
