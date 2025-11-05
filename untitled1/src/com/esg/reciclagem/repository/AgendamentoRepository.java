package com.esg.reciclagem.repository;


import com.esg.reciclagem.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;


public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    List<Agendamento> findByUsuarioId(Long usuarioId);
}