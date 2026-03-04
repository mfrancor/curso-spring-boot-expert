package com.moa.cursos.libraryapi.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.moa.cursos.libraryapi.model.Autor;

public interface AutorReposity extends JpaRepository<Autor, UUID> {

}
