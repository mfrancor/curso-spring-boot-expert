package com.moa.cursos.produtosapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.moa.cursos.produtosapi.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, String> {
  public List<Produto> findByNome(String nome);

}
