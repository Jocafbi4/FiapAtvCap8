package com.esg.reciclagem.service;

import com.esg.reciclagem.model.PontoColeta;
import com.esg.reciclagem.repository.PontoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PontoService {

    private final PontoRepository repo;

    public PontoService(PontoRepository repo) {
        this.repo = repo;
    }

    public List<PontoColeta> listarPontos() {
        return repo.findAll();
    }

    public PontoColeta salvarPonto(PontoColeta ponto) {
        return repo.save(ponto);
    }

    public void deletarPonto(Long id) {
        repo.deleteById(id);
    }

    public PontoColeta buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }
}