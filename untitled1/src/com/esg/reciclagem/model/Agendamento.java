package com.esg.reciclagem.model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "agendamento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long usuarioId;
    private Long pontoId;
    private LocalDateTime dataSolicitada;
    private String status; // AGENDADO, REALIZADO, CANCELADO
    private String obs;
}