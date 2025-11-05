package com.esg.reciclagem.repository;


import com.esg.reciclagem.model.PontoColeta;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PontoRepository extends JpaRepository<PontoColeta, Long> {
}