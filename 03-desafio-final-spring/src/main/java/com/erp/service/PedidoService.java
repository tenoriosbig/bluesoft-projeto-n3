package com.erp.service;

import com.erp.dto.PedidoRequestDTO;
import com.erp.dto.PedidoResponseDTO;
import com.erp.exception.RecursoNaoEncontradoException;
import com.erp.exception.RegraNegocioException;
import com.erp.exception.TransicaoStatusInvalidaException;
import com.erp.model.*;
import com.erp.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;

    // --- MÉTODOS DA FASE 3 ---

    @Transactional
    public PedidoResponseDTO criar(PedidoRequestDTO request) {
        Cliente cliente = clienteService.buscarPorId(request.getClienteId());

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setStatus(StatusPedido.ABERTO);

        List<ItemPedido> itens = request.getItens().stream().map(dto -> {
            Produto produto = produtoService.buscarPorId(dto.getProdutoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado: " + dto.getProdutoId()));

            if (produto.getEstoque() < dto.getQuantidade()) {
                throw new RegraNegocioException("Estoque insuficiente para: " + produto.getNome());
            }

            // Abate do estoque na criação
            produto.setEstoque(produto.getEstoque() - dto.getQuantidade());

            ItemPedido item = new ItemPedido();
            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(dto.getQuantidade());
            item.setPrecoUnitario(produto.getPreco());
            return item;
        }).collect(Collectors.toList());

        pedido.setItens(itens);
        pedido.setTotal(itens.stream().mapToDouble(i -> i.getQuantidade() * i.getPrecoUnitario()).sum());

        return converterParaResponseDTO(pedidoRepository.save(pedido));
    }

    // --- MÉTODOS DA FASE 4 (STATUS E REGRAS AVANÇADAS) ---

    @Transactional
    public PedidoResponseDTO atualizarStatus(Long id, StatusPedido novoStatus) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado: " + id));

        // 1. Validar se a transição é permitida pela matriz
        validarTransicao(pedido.getStatus(), novoStatus);

        // 2. Se for CANCELADO, devolver os itens ao estoque
        if (novoStatus == StatusPedido.CANCELADO) {
            devolverEstoque(pedido);
        }

        pedido.setStatus(novoStatus);
        return converterParaResponseDTO(pedidoRepository.save(pedido));
    }

    private void validarTransicao(StatusPedido atual, StatusPedido novo) {
        boolean valida = false;

        switch (atual) {
            case ABERTO:
                if (novo == StatusPedido.PROCESSANDO || novo == StatusPedido.CANCELADO) valida = true;
                break;
            case PROCESSANDO:
                if (novo == StatusPedido.ENVIADO || novo == StatusPedido.CANCELADO) valida = true;
                break;
            case ENVIADO:
                // ENVIADO para CANCELADO é negado conforme a matriz
                valida = (novo == StatusPedido.ENTREGUE); 
                break;
            case CANCELADO:
            case ENTREGUE:
                // Pedidos encerrados não mudam mais de status
                valida = false;
                break;
        }

        if (!valida) {
            throw new TransicaoStatusInvalidaException("Não é permitido mudar de " + atual + " para " + novo);
        }
    }

    private void devolverEstoque(Pedido pedido) {
        pedido.getItens().forEach(item -> {
            Produto produto = item.getProduto();
            produto.setEstoque(produto.getEstoque() + item.getQuantidade());
            // O Spring Data JPA salva automaticamente as alterações no produto dentro da transação
        });
    }

    // --- MÉTODOS DE CONSULTA ---

    public List<PedidoResponseDTO> listarTodos() {
        return pedidoRepository.findAll().stream()
                .map(this::converterParaResponseDTO)
                .collect(Collectors.toList());
    }

    public List<PedidoResponseDTO> listarPorCliente(Long clienteId) {
        Cliente cliente = clienteService.buscarPorId(clienteId);
        return pedidoRepository.findByCliente(cliente).stream()
                .map(this::converterParaResponseDTO)
                .collect(Collectors.toList());
    }

    public PedidoResponseDTO buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .map(this::converterParaResponseDTO)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado"));
    }

    private PedidoResponseDTO converterParaResponseDTO(Pedido pedido) {
        PedidoResponseDTO response = new PedidoResponseDTO();
        response.setId(pedido.getId());
        response.setNomeCliente(pedido.getCliente().getNome());
        response.setDataPedido(pedido.getDataPedido());
        response.setStatus(pedido.getStatus());
        response.setTotal(pedido.getTotal());
        response.setItens(pedido.getItens().stream().map(item -> {
            PedidoResponseDTO.ItemResponseDTO itemResp = new PedidoResponseDTO.ItemResponseDTO();
            itemResp.setNomeProduto(item.getProduto().getNome());
            itemResp.setQuantidade(item.getQuantidade());
            itemResp.setPrecoUnitario(item.getPrecoUnitario());
            return itemResp;
        }).collect(Collectors.toList()));
        return response;
    }
}