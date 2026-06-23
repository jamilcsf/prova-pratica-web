package com.prova.pratica.controller;

import com.prova.pratica.model.Cadastro;
import com.prova.pratica.service.CadastroService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cadastros")
public class CadastroController {
  private final CadastroService service;

  public CadastroController(CadastroService service) {
    this.service = service;
  }

  @GetMapping
  public List<Cadastro> listar() {
    return service.listarTodos();
  }

  @GetMapping("/{id}")
  public Cadastro buscar(@PathVariable Long id) {
    return service.buscarPorId(id);
  }

  @PostMapping
  public Cadastro adicionar(@RequestBody Cadastro cadastro) {
    return service.salvar(cadastro);
  }

  @PutMapping("/{id}")
  public Cadastro atualizar(@PathVariable Long id, @RequestBody Cadastro cadastro) {
    return service.atualizar(id, cadastro);
  }

  @DeleteMapping("/{id}")
  public void deletar(@PathVariable Long id) {
    service.excluir(id);
  }
}