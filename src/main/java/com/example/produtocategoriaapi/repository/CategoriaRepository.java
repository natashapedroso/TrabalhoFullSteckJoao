package com.example.produtocategoriaapi.repository;

import com.example.produtocategoriaapi.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}