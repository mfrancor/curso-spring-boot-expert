package com.moa.cursos.produtosapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "produto") // Opcional, pois o nome da tabela é igual ao nome da classe
public class Produto {

  @Id
  @Column(name = "id")
  private String id;

  // Não precisaria da anotação @Column, pois o nome do atributo é igual ao nome
  // da coluna
  @Column(name = "nome")
  private String nome;

  @Column(name = "descricao")
  private String descricao;

  @Column(name = "preco")
  private Double preco;
}
