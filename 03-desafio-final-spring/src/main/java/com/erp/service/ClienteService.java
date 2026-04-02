package com.erp.service;

import com.erp.exception.*;
import com.erp.model.Cliente;
import com.erp.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        // Se não achar, lança nossa exceção customizada (vira 404 no Handler)
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado com ID: " + id));
    }
 
    public Cliente salvar(Cliente cliente) {
        // Antes de salvar, verifica se o e-mail já existe 
        if (repository.findByEmail(cliente.getEmail()).isPresent()) {
            throw new RegraNegocioException("E-mail já cadastrado no sistema");
        }
        return repository.save(cliente);
    }
   
    public Cliente atualizar(Long id, Cliente dadosNovos) {
        Cliente existente = buscarPorId(id); // Garante que existe ou lança 404

        // Regra do PUT: Validar se o novo e-mail pertence a OUTRO cliente
        repository.findByEmail(dadosNovos.getEmail()).ifPresent(outroCliente -> {
            if (!outroCliente.getId().equals(id)) {
                throw new RegraNegocioException("Este e-mail já pertence a outro cliente");
            }
        });

        existente.setNome(dadosNovos.getNome());
        existente.setEmail(dadosNovos.getEmail());
        existente.setCpf(dadosNovos.getCpf());
        return repository.save(existente);
    }

    public void deletar(Long id) {
        Cliente cliente = buscarPorId(id); // Garante que existe antes de deletar
        repository.delete(cliente);
    }
}