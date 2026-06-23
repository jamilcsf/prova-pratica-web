package com.prova.pratica.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "gerenciamento")
public class Gerenciamento {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String cliente;

  @ManyToMany
  @JoinTable(name = "pedido_cadastro", joinColumns = @JoinColumn(name = "pedido_id"), inverseJoinColumns = @JoinColumn(name = "cadastro_id"))
  private List<Cadastro> cadastros;

  public Gerenciamento() {
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getCliente() {
    return cliente;
  }

  public void setCliente(String cliente) {
    this.cliente = cliente;
  }

  public List<Cadastro> getCadastros() {
    return cadastros;
  }

  public void setCadastros(List<Cadastro> cadastros) {
    this.cadastros = cadastros;
  }
}
