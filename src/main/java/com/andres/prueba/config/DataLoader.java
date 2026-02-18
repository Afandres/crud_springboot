package com.andres.prueba.config;

import com.andres.prueba.model.Categoria;
import com.andres.prueba.model.Producto;
import com.andres.prueba.repository.CategoriaRepository;
import com.andres.prueba.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    @Autowired
    private ProductoRepository productoRepository;
    
    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Solo cargar datos si la base está vacía
        if (categoriaRepository.count() == 0) {
            System.out.println("📦 Cargando datos iniciales en MySQL...");
            
            // Crear categorías
            Categoria electronica = new Categoria();
            electronica.setNombre("Electrónica");
            electronica.setDescripcion("Productos electrónicos, computadoras, smartphones y gadgets");
            
            Categoria ropa = new Categoria();
            ropa.setNombre("Ropa");
            ropa.setDescripcion("Prendas de vestir para hombre, mujer y niños");
            
            Categoria hogar = new Categoria();
            hogar.setNombre("Hogar");
            hogar.setDescripcion("Artículos para el hogar, muebles y decoración");
            
            Categoria deportes = new Categoria();
            deportes.setNombre("Deportes");
            deportes.setDescripcion("Artículos deportivos, ropa y accesorios");
            
            Categoria libros = new Categoria();
            libros.setNombre("Libros");
            libros.setDescripcion("Libros, revistas y material de lectura");
            
            categoriaRepository.saveAll(Arrays.asList(electronica, ropa, hogar, deportes, libros));
            
            // Crear productos
            Producto laptop = new Producto();
            laptop.setNombre("Laptop HP Pavilion");
            laptop.setDescripcion("Laptop HP Pavilion 15.6 pulgadas, 16GB RAM, 512GB SSD, Intel Core i7");
            laptop.setPrecio(new BigDecimal("899.99"));
            laptop.setStock(15);
            laptop.setCategoria(electronica);
            
            Producto smartphone = new Producto();
            smartphone.setNombre("Smartphone Samsung Galaxy");
            smartphone.setDescripcion("Samsung Galaxy S23, 256GB, 8GB RAM, Pantalla AMOLED");
            smartphone.setPrecio(new BigDecimal("699.99"));
            smartphone.setStock(25);
            smartphone.setCategoria(electronica);
            
            Producto camisa = new Producto();
            camisa.setNombre("Camisa Polo");
            camisa.setDescripcion("Camisa manga corta, algodón, color azul marino");
            camisa.setPrecio(new BigDecimal("29.99"));
            camisa.setStock(100);
            camisa.setCategoria(ropa);
            
            Producto pantalon = new Producto();
            pantalon.setNombre("Pantalón Jeans");
            pantalon.setDescripcion("Pantalón jeans clásico, talle regular, color azul");
            pantalon.setPrecio(new BigDecimal("49.99"));
            pantalon.setStock(75);
            pantalon.setCategoria(ropa);
            
            Producto silla = new Producto();
            silla.setNombre("Silla de escritorio");
            silla.setDescripcion("Silla ergonómica para oficina, ajustable, color negro");
            silla.setPrecio(new BigDecimal("159.99"));
            silla.setStock(20);
            silla.setCategoria(hogar);
            
            Producto mesa = new Producto();
            mesa.setNombre("Mesa de comedor");
            mesa.setDescripcion("Mesa de madera para 6 personas, estilo moderno");
            mesa.setPrecio(new BigDecimal("299.99"));
            mesa.setStock(8);
            mesa.setCategoria(hogar);
            
            Producto pelota = new Producto();
            pelota.setNombre("Balón de fútbol");
            pelota.setDescripcion("Balón profesional, talla 5, cuero sintético");
            pelota.setPrecio(new BigDecimal("39.99"));
            pelota.setStock(50);
            pelota.setCategoria(deportes);
            
            Producto libro = new Producto();
            libro.setNombre("Clean Code");
            libro.setDescripcion("Libro de programación: Clean Code - Robert C. Martin");
            libro.setPrecio(new BigDecimal("45.99"));
            libro.setStock(30);
            libro.setCategoria(libros);
            
            productoRepository.saveAll(Arrays.asList(
                laptop, smartphone, camisa, pantalon, silla, mesa, pelota, libro
            ));
            
            System.out.println("✅ Datos iniciales cargados exitosamente:");
            System.out.println("   - " + categoriaRepository.count() + " categorías");
            System.out.println("   - " + productoRepository.count() + " productos");
        }
    }
}