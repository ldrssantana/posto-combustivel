package com.leandro.posto_combustivel.service;


import com.leandro.posto_combustivel.infrasctruture.entities.TiposDeCombustivel;
import com.leandro.posto_combustivel.infrasctruture.repositories.TipoDeCombustivelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TiposDeCombustivelService {

    private final TipoDeCombustivelRepository tipoDeCombustivelRepository;

    public void criar(TiposDeCombustivel tiposDeCombustivel) {
        tipoDeCombustivelRepository.save(tiposDeCombustivel);
    }

    private TiposDeCombustivel buscarTiposDeCombustivelPorId(Integer id) {
       return  tipoDeCombustivelRepository.findById(id).orElseThrow( () ->
                new NullPointerException("Tipo de combustivel não encontrada pelo id" + id));
    }


    private List<TiposDeCombustivel> buscarTipoCombustivel() {
        return tipoDeCombustivelRepository.findAll();
    }

    @Transactional
    public void deletarTipoDeCombustivel(Integer id) {
        tipoDeCombustivelRepository.deleteById(id);
    }

    private void alterarTipoCombustivel( Integer id, TiposDeCombustivel tiposDeCombustivel) {
        TiposDeCombustivel tiposDeCombustivel1 = buscarTiposDeCombustivelPorId(id);
        tiposDeCombustivel.setId(tiposDeCombustivel1.getId());
        tipoDeCombustivelRepository.save(tiposDeCombustivel);

    }
}
