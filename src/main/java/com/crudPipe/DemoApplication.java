package com.crudPipe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = {"com.crudPipe.model", "crudPipe.model"})
@EnableJpaRepositories(basePackages = {"com.crudPipe.repository", "crudPipe.repository"})
@ComponentScan(basePackages = {"com.crudPipe", "crudPipe"})
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}