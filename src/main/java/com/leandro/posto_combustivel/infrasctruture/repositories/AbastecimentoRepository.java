package com.leandro.posto_combustivel.infrasctruture.repositories;

import com.leandro.posto_combustivel.infrasctruture.entities.Abastecimento;
import com.leandro.posto_combustivel.infrasctruture.entities.TiposDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AbastecimentoRepository extends JpaRepository<Abastecimento, Integer> {
}
