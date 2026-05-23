package com.oficina.api;

import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio para operaciones CRUD
public interface ArticuloRepository extends JpaRepository<Articulo, Long> {
}