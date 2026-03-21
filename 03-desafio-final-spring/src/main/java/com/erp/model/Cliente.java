package com.erp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Pattern(
        regexp = "^\\S+\\s+\\S+.*$", 
        message = "O nome deve conter pelo menos nome e sobrenome") // @Pattern com essa Regex exige: Letras + Espaço + Letras
    private String nome;

    @Email
    @Column(unique = true) // Não permite cadastrar dois clientes com o mesmo e-mail
    private String email;

    @NotBlank(message = "O CPF é obrigatório")
    @Size(min = 11, max = 11, message = "O CPF deve ter exatamente 11 números") // Força 11 caracteres
    @Pattern(regexp = "\\d{11}", message = "O CPF deve conter apenas números") // Garante que não tenha letras ou traços
    private String cpf;
}