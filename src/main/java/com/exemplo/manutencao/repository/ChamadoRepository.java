package com.exemplo.manutencao.repository;

import com.exemplo.manutencao.entity.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
}
