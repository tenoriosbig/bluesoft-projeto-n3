package com.erp.repository;

import com.erp.model.Pedido;
import com.erp.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByCliente(Cliente cliente); // Necessário para o filtro no Controller
}