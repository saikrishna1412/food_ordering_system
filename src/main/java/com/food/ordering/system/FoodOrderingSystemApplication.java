package com.food.ordering.system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FoodOrderingSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodOrderingSystemApplication.class, args);
        System.out.println("\n=======================================================");
        System.out.println("   BITEBUDDY BACKEND IS RUNNING SUCCESSFULLY ON PORT 8080");
        System.out.println("=======================================================\n");
    }
}
