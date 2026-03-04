package com.moa.cursos.libraryapi.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.moa.cursos.libraryapi.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, UUID> {

}
