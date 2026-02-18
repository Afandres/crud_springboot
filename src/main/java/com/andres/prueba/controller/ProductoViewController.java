package com.andres.prueba.controller;

import com.andres.prueba.model.Producto;
import com.andres.prueba.service.CategoriaService;
import com.andres.prueba.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoViewController {
    
    @Autowired
    private ProductoService productoService;
    
    @Autowired
    private CategoriaService categoriaService;
    
    @GetMapping
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoService.findAll());
        model.addAttribute("categorias", categoriaService.findAll());
        return "productos/lista";
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaService.findAll());
        return "productos/formulario";
    }
    
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", productoService.findById(id));
        model.addAttribute("categorias", categoriaService.findAll());
        return "productos/formulario";
    }
    
    @GetMapping("/categoria/{categoriaId}")
    public String listarPorCategoria(@PathVariable Long categoriaId, Model model) {
        model.addAttribute("productos", productoService.findByCategoriaId(categoriaId));
        model.addAttribute("categorias", categoriaService.findAll());
        model.addAttribute("categoria", categoriaService.findById(categoriaId));
        return "productos/lista";
    }
}