package com.leandro.posto_combustivel.infrasctruture.repositories;

import com.leandro.posto_combustivel.infrasctruture.entities.TiposDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoDeCombustivelRepository extends JpaRepository<TiposDeCombustivel, Integer> {
}
