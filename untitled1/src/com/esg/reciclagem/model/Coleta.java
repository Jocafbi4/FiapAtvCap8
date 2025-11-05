package com.esg.reciclagem.model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "coleta")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Coleta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long agendamentoId;
    private Long pontoId;
    private Long usuarioId;
    private String tipoMaterial;
    private Double pesoKg;
    private LocalDateTime dataRealizacao;
    private String destino;
}