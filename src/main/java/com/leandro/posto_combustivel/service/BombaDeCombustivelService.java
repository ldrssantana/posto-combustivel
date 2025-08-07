package com.leandro.posto_combustivel.service;


import com.leandro.posto_combustivel.infrasctruture.entities.BombasDeCombustivel;
import com.leandro.posto_combustivel.infrasctruture.repositories.BombaDeCombustivelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BombaDeCombustivelService {

    private final BombaDeCombustivelRepository bombaDeCombustivelRepository;

    public void criar(BombasDeCombustivel bombasDeCombustivel) {
        bombaDeCombustivelRepository.save(bombasDeCombustivel);
    }

    public BombasDeCombustivel buscarBombaCombustivelPorId(Integer id) {
       return  bombaDeCombustivelRepository.findById(id).orElseThrow( () ->
                new NullPointerException("Bomba de combustivel não encontrada pelo id" + id));
    }


    public List<BombasDeCombustivel> buscarBombaCombustivel() {
        return bombaDeCombustivelRepository.findAll();
    }

    @Transactional
    public void deletarBombaDeCombustivel(Integer id) {
        bombaDeCombustivelRepository.deleteById(id);
    }

    public void alterarBombaCombustivel( Integer id, BombasDeCombustivel bombasDeCombustivel) {
        BombasDeCombustivel bomba = buscarBombaCombustivelPorId(id);
        bombasDeCombustivel.setId(bomba.getId());
        bombaDeCombustivelRepository.save(bombasDeCombustivel);

    }
}
