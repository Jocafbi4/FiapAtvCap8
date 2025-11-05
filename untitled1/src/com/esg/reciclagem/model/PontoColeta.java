package com.esg.reciclagem.model;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "ponto_coleta")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PontoColeta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String endereco;
    private String cidade;
    private Double capacidadeKg;
    private Double ocupacaoAtualKg;
    @Lob
    private String tiposAceitos; // JSON ou CSV
    private Boolean ativo = true;
}