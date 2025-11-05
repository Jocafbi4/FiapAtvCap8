package com.esg.reciclagem.model;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column(unique = true)
    private String email;
    private String senha;
    private String tipo; // CIDADAO, OPERADOR, ADMIN
    private Boolean ativo = true;
}