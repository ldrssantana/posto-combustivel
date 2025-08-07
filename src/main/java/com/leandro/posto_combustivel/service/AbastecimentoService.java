package com.leandro.posto_combustivel.service;

import com.leandro.posto_combustivel.infrasctruture.entities.Abastecimento;
import com.leandro.posto_combustivel.infrasctruture.entities.BombasDeCombustivel;
import com.leandro.posto_combustivel.infrasctruture.repositories.AbastecimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AbastecimentoService {

    private final AbastecimentoRepository abastecimentoRepository;
    private final BombaDeCombustivelService bombaDeCombustivelService;

    public void abastecer(Integer idbomba, Long litros){
        BombasDeCombustivel bomba =  bombaDeCombustivelService.buscarBombaCombustivelPorId(idbomba);
        BigDecimal valorTotal = bomba.getTiposcombustivel()
                .getPrecoPorLitro().multiply(BigDecimal.valueOf(litros));

        Abastecimento abastecimento =  Abastecimento.builder()
                .dataAbastecimento(LocalDate.now())
                .bombasDeCombustivel(bomba)
                .valorTotal(valorTotal)
                .quantidadeEmLitros(litros)
                .build();


        abastecimentoRepository.save(abastecimento);
    }

    public List<Abastecimento> buscarAbastecimentos(){
       return  abastecimentoRepository.findAll();
    }

}
