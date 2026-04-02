package com.erp.model; // Define o pacote onde a classe está localizada 

import jakarta.persistence.*; // Importa as anotações do JPA para banco de dados 
import lombok.*; // Importa o Lombok para reduzir código repetitivo 
import java.time.LocalDateTime; // Para trabalhar com datas e horas 
import java.util.List; // Para trabalhar com a lista de itens 

@Entity // Diz ao Hibernate que esta classe será uma tabela no banco 
@Getter @Setter // Gera os métodos Get e Set automaticamente 
@NoArgsConstructor // Cria o construtor vazio obrigatório para o Hibernate 
@AllArgsConstructor // Cria o construtor com todos os campos 
public class Pedido {

    @Id // Define o campo como a Chave Primária 
    @GeneratedValue(strategy = GenerationType.IDENTITY) // O banco gera o ID automaticamente 
    private Long id;

    // Relacionamento: Muitos pedidos para um único Cliente 
    @ManyToOne 
    @JoinColumn(name = "cliente_id") // Define o nome da coluna (FK) no banco 
    private Cliente cliente;

    // Registra a data e hora em que o pedido foi gerado 
    private LocalDateTime dataPedido;

    // Mapeia o Enum de status como uma String (texto) no banco de dados 
    @Enumerated(EnumType.STRING) 
    private StatusPedido status; // Usa os valores ABERTO, PROCESSANDO, etc.

    // Valor total da soma de todos os itens do pedido 
    private Double total;

    // Relacionamento: Um pedido pode ter vários itens 
    // mappedBy: Indica que o campo 'pedido' na classe ItemPedido é o dono da relação
    // cascade: Se apagares o Pedido, todos os ItemPedido associados serão apagados 
    // orphanRemoval: Garante que itens removidos da lista sejam apagados do banco 
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedido> itens;
}