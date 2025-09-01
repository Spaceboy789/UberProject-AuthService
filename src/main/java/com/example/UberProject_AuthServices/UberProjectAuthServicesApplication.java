package com.example.UberProject_AuthServices;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@EntityScan(basePackages = {
        "com.example.UberProject_EntityService.models", // Passenger and other entities
        "com.example.UberProject_AuthServices.models"   // If you have entities locally too
})
public class UberProjectAuthServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(UberProjectAuthServicesApplication.class, args);
	}

}
