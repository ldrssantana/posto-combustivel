package com.leandro.posto_combustivel.infrasctruture.repositories;

import com.leandro.posto_combustivel.infrasctruture.entities.BombasDeCombustivel;
import com.leandro.posto_combustivel.infrasctruture.entities.TiposDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BombaDeCombustivelRepository extends JpaRepository<BombasDeCombustivel, Integer> {
}
