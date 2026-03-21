package com.erp.service;

import com.erp.model.Produto;
import com.erp.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service 
@RequiredArgsConstructor // Cria construtor para injeção do Repository
public class ProdutoService {

    private final ProdutoRepository repository; // Injeção via construtor (final)

    public List<Produto> listarTodos() {
        return repository.findAll(); // Busca todos produtos no banco
    }

    public Optional<Produto> buscarPorId(Long id) {
        return repository.findById(id); // Retorna um Optional (pode ou não existir)
    }

    public Produto salvar(Produto produto) {
        return repository.save(produto); // Persiste no banco
    }

    // Lógica de atualização
    public Optional<Produto> atualizar(Long id, Produto dadosNovos) {
        return repository.findById(id).map(produtoExistente -> {
            produtoExistente.setNome(dadosNovos.getNome());
            produtoExistente.setPreco(dadosNovos.getPreco());
            produtoExistente.setEstoque(dadosNovos.getEstoque());
            return repository.save(produtoExistente); // Salva as mudanças
        });
    }

    public boolean deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false; // Retorna falso se não existir para o controller decidir o status HTTP
    }
}