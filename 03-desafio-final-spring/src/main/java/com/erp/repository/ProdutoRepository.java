package com.erp.repository;

import com.erp.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface ProdutoRepository extends JpaRepository<Produto, Long> { // Ao estender JpaRepository, ganhamos os métodos save(), findAll(), findById(), etc.
}