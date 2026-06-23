package com.prova.pratica.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cadastro")
public class Cadastro {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nome;
  private String destino;
  private Integer inicio;
  private Integer retorno;
  private String motivo;
  private String status;

  public Cadastro() {
  }

  public Cadastro(Long id, String nome, String destino, Integer inicio, Integer retorno, String motivo, String status) {
    this.id = id;
    this.nome = nome;
    this.destino = destino;
    this.inicio = inicio;
    this.retorno = retorno;
    this.motivo = motivo;
    this.status = status;
  }

  // Getters e Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getDestino() {
    return destino;
  }

  public void setDestino(String destino) {
    this.destino = destino;
  }

  public Integer getInicio() {
    return inicio;
  }

  public void setInicio(Integer inicio) {
    this.inicio = inicio;
  }

  public Integer getRetorno() {
    return retorno;
  }

  public void setRetorno(Integer retorno) {
    this.retorno = retorno;
  }

  public String getMotivo() {
    return motivo;
  }

  public void setMotivo(String motivo) {
    this.motivo = motivo;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }
}
