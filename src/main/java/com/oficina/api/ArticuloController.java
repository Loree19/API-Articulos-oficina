package com.oficina.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controlador de la API
@RestController
@RequestMapping("/articulos")
public class ArticuloController {

    @Autowired
    private ArticuloRepository repository;

    // Mostrar todos los artículos
    @GetMapping
    public List<Articulo> listar() {
        return repository.findAll();
    }

    // Crear un nuevo artículo
    @PostMapping
    public String guardar(@RequestBody Articulo articulo) {
        repository.save(articulo);
        return "Artículo creado correctamente";
    }

    // Eliminar artículo por ID
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {

        if(repository.existsById(id)) {
            repository.deleteById(id);
            return "Artículo eliminado correctamente";
        }

        return "El artículo no existe";
    }
}