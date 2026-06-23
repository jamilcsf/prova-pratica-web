package com.prova.pratica.repository;

import com.prova.pratica.model.Gerenciamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GerenciamentoRepository extends JpaRepository<Gerenciamento, Long> {
}
