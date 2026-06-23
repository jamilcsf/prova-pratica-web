package com.prova.pratica.service;

import com.prova.pratica.model.Cadastro;
import com.prova.pratica.repository.CadastroRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CadastroService {
  private final CadastroRepository repository;

  public CadastroService(CadastroRepository repository) {
    this.repository = repository;
  }

  public List<Cadastro> listarTodos() {
    return repository.findAll();
  }

  public Cadastro buscarPorId(Long id) {
    return repository.findById(id).orElseThrow(() -> new RuntimeException("Cadastro não encontrado"));
  }

  public Cadastro salvar(Cadastro cadastro) {
    return repository.save(cadastro);
  }

  public Cadastro atualizar(Long id, Cadastro cadastroAtualizado) {
    Cadastro c = buscarPorId(id);
    c.setNome(cadastroAtualizado.getNome());
    c.setDestino(cadastroAtualizado.getDestino());
    c.setInicio(cadastroAtualizado.getInicio());
    c.setRetorno(cadastroAtualizado.getRetorno());
    c.setMotivo(cadastroAtualizado.getMotivo());
    c.setStatus(cadastroAtualizado.getStatus());
    return repository.save(c);
  }

  public void excluir(Long id) {
    repository.deleteById(id);
  }
}
