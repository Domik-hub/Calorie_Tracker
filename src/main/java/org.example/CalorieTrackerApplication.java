package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication

public class CalorieTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CalorieTrackerApplication.class, args);

        System.out.println("   ПРИЛОЖЕНИЕ УСПЕШНО ЗАПУЩЕНО!          ");

    }
}