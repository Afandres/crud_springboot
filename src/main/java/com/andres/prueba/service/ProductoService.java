package com.andres.prueba.service;

import com.andres.prueba.model.Producto;
import com.andres.prueba.model.Categoria;
import com.andres.prueba.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductoService {
    
    @Autowired
    private ProductoRepository productoRepository;
    
    @Autowired
    private CategoriaService categoriaService;
    
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }
    
    public Producto findById(Long id) {
        return productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }
    
    public List<Producto> findByCategoriaId(Long categoriaId) {
        // Verificar que la categoría existe
        categoriaService.findById(categoriaId);
        return productoRepository.findByCategoriaId(categoriaId);
    }
    
    public List<Producto> searchByNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }
    
    public List<Producto> findByPrecioRange(BigDecimal min, BigDecimal max) {
        return productoRepository.findByPrecioBetween(min, max);
    }
    
    public List<Producto> findProductosConStockBajo(Integer stockMinimo) {
        return productoRepository.findProductosConStockBajo(stockMinimo);
    }
    
    @Transactional
    public Producto save(Producto producto) {
        // Verificar que la categoría existe
        Categoria categoria = categoriaService.findById(producto.getCategoria().getId());
        producto.setCategoria(categoria);
        
        // Validar stock (si es null, poner 0)
        if (producto.getStock() == null) {
            producto.setStock(0);
        }
        
        return productoRepository.save(producto);
    }
    
    @Transactional
    public Producto update(Long id, Producto productoDetails) {
        Producto producto = findById(id);
        
        // Actualizar campos si vienen en la solicitud
        if (productoDetails.getNombre() != null) {
            producto.setNombre(productoDetails.getNombre());
        }
        
        if (productoDetails.getDescripcion() != null) {
            producto.setDescripcion(productoDetails.getDescripcion());
        }
        
        if (productoDetails.getPrecio() != null) {
            producto.setPrecio(productoDetails.getPrecio());
        }
        
        if (productoDetails.getStock() != null) {
            producto.setStock(productoDetails.getStock());
        }
        
        // Actualizar categoría si viene
        if (productoDetails.getCategoria() != null && productoDetails.getCategoria().getId() != null) {
            Categoria categoria = categoriaService.findById(productoDetails.getCategoria().getId());
            producto.setCategoria(categoria);
        }
        
        return productoRepository.save(producto);
    }
    
    @Transactional
    public void delete(Long id) {
        Producto producto = findById(id);
        productoRepository.delete(producto);
    }
    
    @Transactional
    public Producto updateStock(Long id, Integer nuevoStock) {
        Producto producto = findById(id);
        producto.setStock(nuevoStock);
        return productoRepository.save(producto);
    }
}