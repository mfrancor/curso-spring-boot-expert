package com.moa.cursos.libraryapi.model;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "livro")
@Data
public class Livro {

  @Id
  @Column(name = "id")
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(name = "isbn", length = 20, nullable = false)
  private String isbn;

  @Column(name = "titulo", length = 150, nullable = false)
  private String titulo;

  @Column(name = "data_publicacao")
  private LocalDate dataPublicacao;

  @Enumerated(EnumType.STRING)
  @Column(name = "genero", length = 30, nullable = false)
  private GeneroLivro genero;

  @Column(name = "preco", precision = 12)
  private Double preco;

  @ManyToOne
  @JoinColumn(name = "id_autor", nullable = false)
  private Autor autor;
}
