package com.saude.poscirurgia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource; // Importe esta classe

@SpringBootApplication
@PropertySource("classpath:application.properties") // Adicione esta linha
public class ViewMedicaApplication {
    public static void main(String[] args) {
        SpringApplication.run(ViewMedicaApplication.class, args);
    }
}