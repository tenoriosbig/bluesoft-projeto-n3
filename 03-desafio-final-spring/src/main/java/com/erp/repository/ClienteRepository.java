package com.erp.repository;

import com.erp.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Método necessário para validar e-mail único 
    Optional<Cliente> findByEmail(String email);
}