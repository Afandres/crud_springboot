package com.andres.prueba.service;

import com.andres.prueba.model.Categoria;
import com.andres.prueba.repository.CategoriaRepository;
import com.andres.prueba.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CategoriaService {
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    @Autowired
    private ProductoRepository productoRepository;
    
    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }
    
    public Categoria findById(Long id) {
        return categoriaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + id));
    }
    
    @Transactional
    public Categoria save(Categoria categoria) {
        // Verificar si ya existe una categoría con el mismo nombre
        if (categoriaRepository.existsByNombre(categoria.getNombre())) {
            throw new RuntimeException("Ya existe una categoría con el nombre: " + categoria.getNombre());
        }
        return categoriaRepository.save(categoria);
    }
    
    @Transactional
    public Categoria update(Long id, Categoria categoriaDetails) {
        Categoria categoria = findById(id);
        
        // Actualizar nombre si viene y es diferente
        if (categoriaDetails.getNombre() != null && 
            !categoriaDetails.getNombre().equals(categoria.getNombre())) {
            
            if (categoriaRepository.existsByNombre(categoriaDetails.getNombre())) {
                throw new RuntimeException("Ya existe una categoría con el nombre: " + categoriaDetails.getNombre());
            }
            categoria.setNombre(categoriaDetails.getNombre());
        }
        
        // Actualizar descripción
        if (categoriaDetails.getDescripcion() != null) {
            categoria.setDescripcion(categoriaDetails.getDescripcion());
        }
        
        return categoriaRepository.save(categoria);
    }
    
    @Transactional
    public void delete(Long id) {
        Categoria categoria = findById(id);
        
        // Verificar si tiene productos asociados
        long cantidadProductos = productoRepository.countByCategoriaId(id);
        if (cantidadProductos > 0) {
            throw new RuntimeException("No se puede eliminar la categoría porque tiene " + 
                                     cantidadProductos + " productos asociados");
        }
        
        categoriaRepository.delete(categoria);
    }
}