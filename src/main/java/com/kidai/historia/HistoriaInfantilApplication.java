package com.kidai.historia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Classe principal da aplicação KidAI História Infantil
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@SpringBootApplication
@EnableJpaAuditing
public class HistoriaInfantilApplication {

    public static void main(String[] args) {
        SpringApplication.run(HistoriaInfantilApplication.class, args);
    }
}
