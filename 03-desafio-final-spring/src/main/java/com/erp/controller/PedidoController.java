package com.erp.controller;

import com.erp.dto.PedidoRequestDTO;
import com.erp.dto.PedidoResponseDTO;
import com.erp.model.StatusPedido;
import com.erp.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService service;

    // POST /pedidos - Criação do pedido
    @PostMapping
    public ResponseEntity<PedidoResponseDTO> criar(@RequestBody PedidoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    // GET /pedidos - Listagem geral ou por cliente
    @GetMapping
    public List<PedidoResponseDTO> listar(@RequestParam(required = false) Long clienteId) {
        if (clienteId != null) {
            return service.listarPorCliente(clienteId);
        }
        return service.listarTodos();
    }

    // GET /pedidos/{id} - Busca por ID 
    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    /**
     * PATCH /pedidos/{id}/status?status={NOVO_STATUS}
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<PedidoResponseDTO> atualizarStatus(
            @PathVariable Long id, 
            @RequestParam StatusPedido status) {
        
        // O Service cuidará da validação da matriz e da devolução do estoque se for CANCELADO
        PedidoResponseDTO pedidoAtualizado = service.atualizarStatus(id, status);
        return ResponseEntity.ok(pedidoAtualizado);
    }
}