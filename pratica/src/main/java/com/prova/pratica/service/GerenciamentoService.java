package com.prova.pratica.service;

import com.prova.pratica.model.Gerenciamento;
import com.prova.pratica.repository.GerenciamentoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GerenciamentoService {
  private final GerenciamentoRepository repository;

  public GerenciamentoService(GerenciamentoRepository repository) {
    this.repository = repository;
  }

  public List<Gerenciamento> listarTodos() {
    return repository.findAll();
  }

  public Gerenciamento buscarPorId(Long id) {
    return repository.findById(id).orElseThrow(() -> new RuntimeException("Gerenciamento não encontrado"));
  }

  public Gerenciamento salvar(Gerenciamento gerenciamento) {
    return repository.save(gerenciamento);
  }

  public void deletar(Long id) {
    repository.deleteById(id);
  }
}