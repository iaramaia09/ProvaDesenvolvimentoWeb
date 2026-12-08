package com.exemplo.manutencao.repository;

import com.exemplo.manutencao.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
