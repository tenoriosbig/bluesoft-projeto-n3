package com.erp.dto;

import com.erp.model.StatusPedido;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter
public class PedidoResponseDTO {
    private Long id;
    private String nomeCliente;
    private LocalDateTime dataPedido;
    private StatusPedido status;
    private Double total;
    private List<ItemResponseDTO> itens;

    @Getter @Setter
    public static class ItemResponseDTO {
        private String nomeProduto;
        private Integer quantidade;
        private Double precoUnitario;
    }
}