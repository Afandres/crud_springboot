package com.andres.prueba;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PruebaApplication {
    public static void main(String[] args) {
        SpringApplication.run(PruebaApplication.class, args);
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║   ✅ CRUD PRODUCTOS CON MYSQL INICIADO        ║");
        System.out.println("║   🚀 Spring Boot 4.0.2 | Java 21              ║");
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.println("║   📝 ENDPOINTS DISPONIBLES:                   ║");
        System.out.println("║   ┌─────────────────────────────────────────┐ ║");
        System.out.println("║   │ CATEGORÍAS:                             │ ║");
        System.out.println("║   │ GET    → http://localhost:8080/api/categorias    │ ║");
        System.out.println("║   │ GET    → http://localhost:8080/api/categorias/{id} │ ║");
        System.out.println("║   │ POST   → http://localhost:8080/api/categorias    │ ║");
        System.out.println("║   │ PUT    → http://localhost:8080/api/categorias/{id} │ ║");
        System.out.println("║   │ DELETE → http://localhost:8080/api/categorias/{id} │ ║");
        System.out.println("║   ├─────────────────────────────────────────┤ ║");
        System.out.println("║   │ PRODUCTOS:                               │ ║");
        System.out.println("║   │ GET    → http://localhost:8080/api/productos     │ ║");
        System.out.println("║   │ GET    → http://localhost:8080/api/productos/{id}  │ ║");
        System.out.println("║   │ GET    → http://localhost:8080/api/productos/categoria/{id} │ ║");
        System.out.println("║   │ POST   → http://localhost:8080/api/productos     │ ║");
        System.out.println("║   │ PUT    → http://localhost:8080/api/productos/{id}  │ ║");
        System.out.println("║   │ DELETE → http://localhost:8080/api/productos/{id}  │ ║");
        System.out.println("║   └─────────────────────────────────────────┘ ║");
        System.out.println("╚════════════════════════════════════════════════╝");
    }
}