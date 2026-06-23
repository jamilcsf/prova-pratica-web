package com.prova.pratica.controller;

import com.prova.pratica.model.Gerenciamento;
import com.prova.pratica.service.GerenciamentoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class GerenciamentoController {
  private final GerenciamentoService service;

  public GerenciamentoController(GerenciamentoService service) {
    this.service = service;
  }

  @GetMapping
  public List<Gerenciamento> listar() {
    return service.listarTodos();
  }

  @GetMapping("/{id}")
  public Gerenciamento buscar(@PathVariable Long id) {
    return service.buscarPorId(id);
  }

  @PostMapping
  public Gerenciamento adicionar(@RequestBody Gerenciamento gerenciamento) {
    return service.salvar(gerenciamento);
  }

  @PutMapping("/{id}")
  public Gerenciamento atualizar(@PathVariable Long id, @RequestBody Gerenciamento g) {
    g.setId(id);
    return service.salvar(g);
  }

  @DeleteMapping("/{id}")
  public void deletar(@PathVariable Long id) {
    service.deletar(id);
  }
}
