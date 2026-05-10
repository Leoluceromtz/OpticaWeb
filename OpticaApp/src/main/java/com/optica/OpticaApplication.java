package com.optica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Spring Boot.
 * Inicia el servidor embebido Tomcat y expone la API REST.
 * 
 * @author TuNombre
 * @version 1.0
 */
@SpringBootApplication
public class OpticaApplication {

    /**
     * Método principal que ejecuta la aplicación.
     * 
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(OpticaApplication.class, args);
        System.out.println("========================================");
        System.out.println(" Servidor backend iniciado correctamente");
        System.out.println(" API disponible en: http://localhost:8080/api");
        System.out.println("========================================");
    }
}